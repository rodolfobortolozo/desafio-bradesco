package io.github.rodolfobortolozo.shopfacil.infrastructure.exceptions;

import java.util.List;

public record ErrorResponse(
        String message,
        Long code,
        String status,
        String objectName,
        List<ErrorObject> errors
) {

}