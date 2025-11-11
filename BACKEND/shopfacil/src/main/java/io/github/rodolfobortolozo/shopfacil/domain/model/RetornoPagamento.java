package io.github.rodolfobortolozo.shopfacil.domain.model;

import lombok.Data;

@Data
public class RetornoPagamento {

    private String token;
    private String urlAcesso;
    private String textoQrCode;
    private String base64QrCode;
}
