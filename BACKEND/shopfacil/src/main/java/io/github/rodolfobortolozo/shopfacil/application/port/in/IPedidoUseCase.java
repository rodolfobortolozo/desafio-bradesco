package io.github.rodolfobortolozo.shopfacil.application.port.in;

import io.github.rodolfobortolozo.shopfacil.domain.model.Pedido;
import io.github.rodolfobortolozo.shopfacil.domain.model.RetornoPagamento;

import java.util.List;

public interface IPedidoUseCase {

    Pedido criarPedido(Pedido pedido);
    Pedido buscarPedidoPorId(Long id);
    Pedido finalizarPedido(Long id);
    List<Pedido> listarPedidos();

    void pagamentoPorPix(Pedido pedido, RetornoPagamento retornoPagamento);


}
