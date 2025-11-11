package io.github.rodolfobortolozo.shopfacil.infrastructure.dto.pixbradesco;

public record EnderecoCompradorDTO(
        String cep,
        String logradouro,
        String numero,
        String bairro,
        String cidade,
        String uf
) {
}
