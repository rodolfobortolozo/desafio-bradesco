package io.github.rodolfobortolozo.shopfacil.infrastructure.dto.pixbradesco;

public record CompradorPixDTO(
        String nome,
        String documento,
        EnderecoCompradorDTO comprador
) {
}