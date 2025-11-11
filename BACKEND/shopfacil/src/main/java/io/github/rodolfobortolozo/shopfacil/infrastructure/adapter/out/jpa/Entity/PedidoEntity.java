package io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.jpa.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Entity
@Table(name = "TB003_PEDIDO")
public class PedidoEntity implements BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDPEDIDO")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "IDCLIENTE")
    private ClienteEntity cliente;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemPedidoEntity> itens;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "urlToken")
    private String urlToken;

    @Column(name = "TOKEN")
    private String token;

    @Column(name = "TIPOPAGAMENTO")
    private String tipoPagamento;

    @Column(name = "TEXTOQRCODE", length = 2000)
    private String textoQrCode;

    @Column(name = "BASE64QRCODE", length = 2000)
    private String base64QrCode;

}
