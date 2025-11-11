package io.github.rodolfobortolozo.shopfacil.infrastructure.dto.pixbradesco;

public record PedidoPixDTO(
        String numero,
        Long valor,
        String descricao,
        String expiracao,
        Long formato
) {
}
