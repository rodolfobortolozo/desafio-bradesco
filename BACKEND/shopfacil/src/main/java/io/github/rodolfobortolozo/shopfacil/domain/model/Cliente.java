package io.github.rodolfobortolozo.shopfacil.domain.model;

import lombok.Data;

@Data
public class Cliente {
    private Long id;
    private String nome;
    private String documento;
    private Endereco endereco;
    private String ip;
    private String userAgent;
    private String confirmacaoPagamento;
}
