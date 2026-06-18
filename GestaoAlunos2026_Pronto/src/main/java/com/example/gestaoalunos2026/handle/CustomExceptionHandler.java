package com.example.gestaoalunos2026.handle;

import com.example.gestaoalunos2026.exceptions.ExceptionResponse;
import com.example.gestaoalunos2026.exceptions.RequisicaoInvalidaException;
import com.example.gestaoalunos2026.exceptions.AcessoNaoAutorizadoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Date;

@ControllerAdvice
@RestController
public class CustomExceptionHandler extends ResponseEntityExceptionHandler {

    // Tratamento para exceções genéricas (erro interno)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleAllExceptions(Exception ex) {
        ExceptionResponse response = new ExceptionResponse(
                new Date(),
                "Ocorreu um erro interno no servidor",
                ex.getMessage()
        );
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // Tratamento para requisições inválidas (BAD_REQUEST)
    @ExceptionHandler(RequisicaoInvalidaException.class)
    public ResponseEntity<ExceptionResponse> handleRequisicaoInvalida(RequisicaoInvalidaException ex) {
        ExceptionResponse response = new ExceptionResponse(
                new Date(),
                "Requisição inválida",
                ex.getMessage()
        );
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // Tratamento para acesso não autorizado (UNAUTHORIZED)
    @ExceptionHandler(AcessoNaoAutorizadoException.class)
    public ResponseEntity<ExceptionResponse> handleAcessoNaoAutorizado(AcessoNaoAutorizadoException ex) {
        ExceptionResponse response = new ExceptionResponse(
                new Date(),
                "Acesso não autorizado",
                ex.getMessage()
        );
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }
}