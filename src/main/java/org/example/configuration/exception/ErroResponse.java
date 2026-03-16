package org.example.configuration.exception;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
public class ErroResponse {
    private LocalDateTime timestamp;
    private Integer status;
    private String error;
    private String message;
    private List<CampoErro> campos; // Útil para erros de formulário (@Valid)

    @Getter
    @Builder
    public static class CampoErro {
        private String campo;
        private String mensagem;
    }
}