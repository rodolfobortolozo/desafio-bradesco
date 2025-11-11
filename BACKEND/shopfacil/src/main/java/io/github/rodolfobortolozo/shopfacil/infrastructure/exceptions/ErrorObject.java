package io.github.rodolfobortolozo.shopfacil.infrastructure.exceptions;

public record ErrorObject(
        String field,
        String message,
        Object parameter) {

}