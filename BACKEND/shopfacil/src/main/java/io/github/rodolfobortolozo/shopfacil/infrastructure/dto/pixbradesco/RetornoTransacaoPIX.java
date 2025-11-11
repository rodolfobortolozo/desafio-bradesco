package io.github.rodolfobortolozo.shopfacil.infrastructure.dto.pixbradesco;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RetornoTransacaoPIX(
        @JsonProperty("merchant_id")
        String merchantId,

        @JsonProperty("meio_pagamento")
        String meioPagamento,

        PedidoPixDTO pedido,

        DadosTokenPix pix,

        Status status
) {}