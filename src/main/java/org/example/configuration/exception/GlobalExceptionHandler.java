package org.example.configuration.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(ExceptionPersonalizada.class)
    public ResponseEntity<ErroResponse> handleExceptionPersonalizada(ExceptionPersonalizada ex) {

        ErroResponse erro = ErroResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("Erro de Negócio")
                .message(ex.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {

        // Pega todos os campos que falharam na validação do DTO
        List<ErroResponse.CampoErro> errosDeCampo = ex.getBindingResult()
                .getAllErrors()
                .stream()
                .map(error -> ErroResponse.CampoErro.builder()
                        .campo(((FieldError) error).getField())
                        .mensagem(error.getDefaultMessage())
                        .build())
                .collect(Collectors.toList());

        ErroResponse erro = ErroResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("Erro de Validação de Dados")
                .message("Um ou mais campos estão inválidos. Faça o preenchimento correto e tente novamente.")
                .campos(errosDeCampo)
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponse> handleAllUncaughtException(Exception ex) {

        ErroResponse erro = ErroResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error("Erro Interno do Servidor")
                .message("Ocorreu um erro inesperado. Tente novamente mais tarde.")
                // No log você imprime o ex.getMessage() para você ver, mas pro cliente manda a mensagem genérica acima.
                .build();

        // IMPORTANTE: Adicione um log.error("Erro não tratado: ", ex); aqui usando o @Slf4j
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }
}