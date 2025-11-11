package io.github.rodolfobortolozo.shopfacil.infrastructure.dto;

import io.github.rodolfobortolozo.shopfacil.domain.enums.StatusPagamento;

import java.math.BigDecimal;
import java.util.List;

public record PedidoDTO(
        Long id,
        Long idCliente,
        String nomeCliente,
        List<ItemPedidoDTO> itens,
        BigDecimal valorTotal,
        StatusPagamento status,
        String textoQrCode,
        String base64QrCode

) {}

