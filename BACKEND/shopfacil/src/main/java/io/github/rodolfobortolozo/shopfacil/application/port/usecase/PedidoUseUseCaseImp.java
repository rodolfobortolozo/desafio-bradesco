package io.github.rodolfobortolozo.shopfacil.application.port.usecase;

import io.github.rodolfobortolozo.shopfacil.application.port.in.IPedidoUseCase;
import io.github.rodolfobortolozo.shopfacil.application.port.out.PagamentoPixPort;
import io.github.rodolfobortolozo.shopfacil.application.port.out.repository.PedidoRepositoryPort;
import io.github.rodolfobortolozo.shopfacil.domain.enums.StatusPagamento;
import io.github.rodolfobortolozo.shopfacil.domain.exception.BusinessException;
import io.github.rodolfobortolozo.shopfacil.domain.model.Pedido;
import io.github.rodolfobortolozo.shopfacil.domain.model.RetornoPagamento;

import java.util.List;

public class PedidoUseUseCaseImp implements IPedidoUseCase {

    private final PedidoRepositoryPort<Pedido> repository;
    private final PagamentoPixPort pagamentoPixPort;

    public PedidoUseUseCaseImp(PedidoRepositoryPort repository, PagamentoPixPort pagamentoPixPort) {
        this.repository = repository;
        this.pagamentoPixPort = pagamentoPixPort;
    }

    @Override
    public Pedido criarPedido(Pedido pedido) {
        return repository.salvar(pedido);
    }

    @Override
    public Pedido buscarPedidoPorId(Long id) {
        return repository.buscarPorId(id);
    }

    @Override
    public Pedido finalizarPedido(Long id) {
        Pedido pedido = repository.buscarPorId(id);

        if(pedido.getStatus() == StatusPagamento.FINALIZADO){
            throw new BusinessException("Pedido #" + pedido.getId() + " já esta com o status finalizado" );
        }

        RetornoPagamento retorno = pagamentoPixPort.pagar(pedido);

        pedido.setToken(retorno.getToken());
        pedido.setUrlToken(retorno.getUrlAcesso());
        pedido.setBase64QrCode(retorno.getBase64QrCode());
        pedido.setTextoQrCode(retorno.getTextoQrCode());
        pedido.finalizarPedido();
        repository.salvar(pedido);

        return pedido;
    }

    @Override
    public List<Pedido> listarPedidos() {
        return repository.listarTodos();
    }

    @Override
    public void pagamentoPorPix(Pedido pedido, RetornoPagamento retornoPagamento) {

        if(retornoPagamento != null || !retornoPagamento.getToken().isEmpty()){

            pedido.setToken(retornoPagamento.getToken());
            pedido.setUrlToken(retornoPagamento.getToken());

            repository.atualizar(pedido.getId(), pedido);
        }
    }


}
