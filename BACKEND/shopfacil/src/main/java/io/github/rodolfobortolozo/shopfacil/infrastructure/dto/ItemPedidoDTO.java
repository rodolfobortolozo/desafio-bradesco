package io.github.rodolfobortolozo.shopfacil.infrastructure.dto;

import java.math.BigDecimal;

public record ItemPedidoDTO(
        Long id,
        String descricao,
        int quantidade,
        BigDecimal valor
) { }
