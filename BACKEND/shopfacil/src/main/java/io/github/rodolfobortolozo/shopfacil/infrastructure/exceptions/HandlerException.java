package io.github.rodolfobortolozo.shopfacil.infrastructure.exceptions;

import io.github.rodolfobortolozo.shopfacil.domain.exception.BusinessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class HandlerException {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> trataErro400(BusinessException ex) {

        var badRequest = HttpStatus.BAD_REQUEST;

        var codigo = ex.getErrorCode() != 0 ? ex.getErrorCode().longValue() :  badRequest.value();

        ErrorResponse error = new ErrorResponse(ex.getMessage(), Long.valueOf(codigo), badRequest.toString(), ex.getClass().getSimpleName(), null);
        return ResponseEntity.status(badRequest).body(error);
    }

    private ErrorResponse getErrorResponse(MethodArgumentNotValidException ex, HttpStatusCode status, List<ErrorObject> errors) {
        return new ErrorResponse("Requisição possui Campo(s) Inválido(s)", (long) status.value(),
                status.toString(), ex.getBindingResult().getObjectName(), errors);
    }

    private List<ErrorObject> getErrors(MethodArgumentNotValidException ex) {
        return ex.getBindingResult().getFieldErrors().stream()
                .map(error -> new ErrorObject(error.getField(), error.getDefaultMessage(), error.getRejectedValue()))
                .toList();
    }


}