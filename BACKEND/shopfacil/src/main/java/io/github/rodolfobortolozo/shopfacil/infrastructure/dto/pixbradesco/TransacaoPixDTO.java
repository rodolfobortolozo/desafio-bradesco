package io.github.rodolfobortolozo.shopfacil.infrastructure.dto.pixbradesco;

import com.fasterxml.jackson.annotation.JsonProperty;


public record TransacaoPixDTO(
        @JsonProperty("merchant_id")
        String merchantId,

        @JsonProperty("meio_pagamento")
        String meioPagamento,

        PedidoPixDTO pedido,

        CompradorPixDTO comprador,

        String ip,

        @JsonProperty("user_agent")
        String userAgent,

        @JsonProperty("token_request_confirmacao_pagamento")
        String confirmacaoPagamento
) { }


