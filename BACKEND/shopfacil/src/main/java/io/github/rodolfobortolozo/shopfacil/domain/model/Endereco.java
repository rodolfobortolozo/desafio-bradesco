package io.github.rodolfobortolozo.shopfacil.domain.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Endereco {
    private String cep;
    private String logradouro;
    private String numero;
    private String bairro;
    private String cidade;
    private String uf;
}
