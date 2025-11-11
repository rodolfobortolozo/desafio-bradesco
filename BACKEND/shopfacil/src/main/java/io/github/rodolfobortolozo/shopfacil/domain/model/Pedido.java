package io.github.rodolfobortolozo.shopfacil.domain.model;

import io.github.rodolfobortolozo.shopfacil.domain.enums.StatusPagamento;
import io.github.rodolfobortolozo.shopfacil.domain.enums.TipoPagamento;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class Pedido {

    private Long id;
    private Cliente cliente;
    List<ItemPedido> itens;
    private StatusPagamento status = StatusPagamento.PENDENTE;

    private BigDecimal totalPago;
    private String urlToken;
    private String token;
    private String textoQrCode;
    private String base64QrCode;


    public BigDecimal getTotalPedido() {
        return itens.stream()
                .map(item -> item.getTotal())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void finalizarPedido(){
        this.status = StatusPagamento.FINALIZADO;
    }

}
