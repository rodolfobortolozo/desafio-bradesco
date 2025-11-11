package io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.jpa;

import io.github.rodolfobortolozo.shopfacil.application.port.out.repository.PedidoRepositoryPort;
import io.github.rodolfobortolozo.shopfacil.domain.model.Pedido;
import io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.jpa.Entity.PedidoEntity;
import io.github.rodolfobortolozo.shopfacil.infrastructure.mapper.PedidoMapper;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.List;

@Component
public class PedidoRepositoryAdapter implements PedidoRepositoryPort<Pedido> {

    private final PedidoRepository pedidoRepository;
    private final ItemPedidoRepository itemPedidoRepository;

    private final PedidoMapper pedidoMapper;

    public PedidoRepositoryAdapter(PedidoRepository pedidoRepository, ItemPedidoRepository itemPedidoRepository, PedidoMapper pedidoMapper) {
        this.pedidoRepository = pedidoRepository;
        this.itemPedidoRepository = itemPedidoRepository;
        this.pedidoMapper = pedidoMapper;
    }

    @Override
    public Pedido salvar(Pedido pedido) {
        PedidoEntity pedidoEntity = pedidoRepository.salvar(pedidoMapper.domainToEntity(pedido));

        pedidoEntity.getItens().stream()
                .forEach( item -> {
                    item.setPedido(pedidoEntity);
                    itemPedidoRepository.salvar(item);
                } );

        return pedidoMapper.entityToDomain(pedidoEntity);
    }

    @Override
    public Pedido buscarPorId(Serializable id) {
        PedidoEntity pedidoEntity = pedidoRepository.buscarPorId(id);
        return pedidoMapper.entityToDomain(pedidoEntity);
    }

    @Override
    public List<Pedido> listarTodos() {
        return pedidoRepository.buscarTodos().stream()
                .map(pedidoMapper::entityToDomain)
                .toList();
    }

    @Override
    public Pedido atualizar(Serializable id, Pedido pedido) {
        return null;
    }

    @Override
    public void deletarPorId(Serializable id) {
        //
    }
}
