package io.github.rodolfobortolozo.shopfacil.infrastructure.dto;

public record ClienteDTO(
        Long id,
        String nome,
        String documento,
        String cep,
        String logradouro,
        String numero,
        String bairro,
        String cidade,
        String uf
) {
}
