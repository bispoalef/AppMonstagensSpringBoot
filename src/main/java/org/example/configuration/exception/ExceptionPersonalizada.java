package org.example.configuration.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.io.Serial;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ExceptionPersonalizada extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 8731215383705464701L;

    public ExceptionPersonalizada(String mensagem) {
        super(mensagem);
    }
}
