package io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.jpa;

import io.github.rodolfobortolozo.shopfacil.application.port.out.repository.ItemPedidoRepositoryPort;
import io.github.rodolfobortolozo.shopfacil.domain.model.ItemPedido;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.List;

@Component
public class ItemPedidoRepositoyAdapter implements ItemPedidoRepositoryPort<ItemPedido> {

    private final ItemPedidoRepository itemPedidoRepository;

    public ItemPedidoRepositoyAdapter(ItemPedidoRepository itemPedidoRepository) {
        this.itemPedidoRepository = itemPedidoRepository;
    }

    @Override
    public ItemPedido salvar(ItemPedido itemPedido) {
        return null;
    }

    @Override
    public ItemPedido buscarPorId(Serializable id) {
        return null;
    }

    @Override
    public List<ItemPedido> listarTodos() {
        return List.of();
    }

    @Override
    public ItemPedido atualizar(Serializable id, ItemPedido itemPedido) {
        return null;
    }

    @Override
    public void deletarPorId(Serializable id) {

    }
}
