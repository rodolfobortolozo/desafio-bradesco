package io.github.rodolfobortolozo.shopfacil.infrastructure.mapper;

import io.github.rodolfobortolozo.shopfacil.domain.model.Cliente;
import io.github.rodolfobortolozo.shopfacil.domain.model.Pedido;
import io.github.rodolfobortolozo.shopfacil.domain.enums.StatusPagamento;
import io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.jpa.Entity.PedidoEntity;
import io.github.rodolfobortolozo.shopfacil.infrastructure.dto.ItemPedidoDTO;
import io.github.rodolfobortolozo.shopfacil.infrastructure.dto.PedidoDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PedidoMapper {

    @Mappings({ @Mapping(target = "cliente", expression = "java(clientePedidoToCliente(pedidoDTO))") })
    Pedido dtoToDomain(PedidoDTO pedidoDTO);

    @Mappings({ @Mapping(target = "status", expression = "java(statusPedidoString(pedido))") })
    PedidoEntity domainToEntity(Pedido pedido);

    @Mappings({ @Mapping(target = "status", expression = "java(statusPedidoEnum(pedidoEntity))") })
    Pedido entityToDomain(PedidoEntity pedidoEntity);

    default PedidoDTO domainToDto(Pedido pedido){

        List<ItemPedidoDTO> itensPedido = pedido.getItens().stream()
                .map(item ->
                        new ItemPedidoDTO(item.getId(),item.getDescricao(),item.getQuantidade(),item.getValor())
                )
                .toList();

        return new PedidoDTO(pedido.getId(),
                pedido.getCliente().getId(),
                pedido.getCliente().getNome(),
                itensPedido,pedido.getTotalPedido(),
                pedido.getStatus(),
                pedido.getTextoQrCode(),
                pedido.getBase64QrCode());
    }

    default Cliente clientePedidoToCliente(PedidoDTO pedidoDTO){
        Cliente cliente = new Cliente();
        cliente.setId(pedidoDTO.idCliente());
        return cliente;
    }


    default String statusPedidoString(Pedido pedido){
        if(pedido.getStatus() != null){
            return pedido.getStatus().getCodigo();
        }
        return  null;
    }

    default StatusPagamento statusPedidoEnum(PedidoEntity pedidoEntity){
        return StatusPagamento.toEnum(pedidoEntity.getStatus());
    }

}
