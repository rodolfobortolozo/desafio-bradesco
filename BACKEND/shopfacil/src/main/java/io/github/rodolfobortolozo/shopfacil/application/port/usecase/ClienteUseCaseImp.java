package io.github.rodolfobortolozo.shopfacil.application.port.usecase;

import io.github.rodolfobortolozo.shopfacil.application.port.in.IClienteUseCase;
import io.github.rodolfobortolozo.shopfacil.application.port.out.repository.ClienteRepositoryPort;
import io.github.rodolfobortolozo.shopfacil.domain.model.Cliente;

import java.util.List;

public class ClienteUseCaseImp implements IClienteUseCase {

    private final ClienteRepositoryPort<Cliente> repository;

    public ClienteUseCaseImp(ClienteRepositoryPort clienteRepositoryPort) {
        this.repository = clienteRepositoryPort;
    }

    @Override
    public Cliente cadastrarCliente(Cliente cliente) {
        return repository.salvar(cliente);
    }

    @Override
    public Cliente atualizar(Long id, Cliente cliente) {
        return repository.atualizar(id, cliente);
    }

    @Override
    public Cliente buscarPorId(Long id) {
        return repository.buscarPorId(id);
    }

    @Override
    public void deltarPorId(Long id) {
        repository.deletarPorId(id);
    }

    @Override
    public List<Cliente> listarCliente() {
        return repository.listarTodos();
    }
}
