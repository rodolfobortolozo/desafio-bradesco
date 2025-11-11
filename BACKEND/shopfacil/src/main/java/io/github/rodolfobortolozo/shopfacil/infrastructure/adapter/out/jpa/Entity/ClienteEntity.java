package io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.jpa.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TB002_CLIENTE")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClienteEntity implements BaseEntity  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDCLIENTE")
    private Long id;

    @Column(name = "NOME")
    private String nome;

    @Column(name = "DOCUMENTO")
    private String documento;

    @Embedded
    private EnderecoEntity endereco;
}
