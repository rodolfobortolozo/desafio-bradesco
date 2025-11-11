package io.github.rodolfobortolozo.shopfacil.application.port.in;

import io.github.rodolfobortolozo.shopfacil.domain.model.Cliente;

import java.util.List;

public interface IClienteUseCase {

    Cliente cadastrarCliente(Cliente cliente);
    Cliente atualizar(Long id, Cliente cliente);
    Cliente buscarPorId(Long id);
    void deltarPorId(Long id);
    List<Cliente> listarCliente();

}
