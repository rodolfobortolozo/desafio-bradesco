package io.github.rodolfobortolozo.shopfacil.domain.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ItemPedido {

    private Long id;
    private String descricao;
    private int quantidade;
    private BigDecimal valor;


    public BigDecimal getTotal(){
        BigDecimal val = valor != null ? valor : BigDecimal.ZERO;
        return val.multiply(new BigDecimal(quantidade));
    }
}
