package io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.jpa.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "TB004_ITEMPEDIDO")
public class ItemPedidoEntity implements BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDITEMPEDIDO")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "IDPEDIDO")
    private PedidoEntity pedido;

    @Column(name = "DESCRICAO")
    private String descricao;

    @Column(name = "QUANTIDADE")
    private int quantidade;

    @Column(name = "VALOR")
    private BigDecimal valor;


}
