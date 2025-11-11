package io.github.rodolfobortolozo.shopfacil.infrastructure.dto.pixbradesco;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DadosTokenPix(
        String token,

        @JsonProperty("url_acesso")
        String urlAcesso,

        String textoQrCode,

        String base64QrCode

){}
