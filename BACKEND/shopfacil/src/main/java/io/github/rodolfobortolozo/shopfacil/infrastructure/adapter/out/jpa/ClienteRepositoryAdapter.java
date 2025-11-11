package io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.jpa;

import io.github.rodolfobortolozo.shopfacil.application.port.out.repository.ClienteRepositoryPort;
import io.github.rodolfobortolozo.shopfacil.domain.model.Cliente;
import io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.jpa.Entity.ClienteEntity;
import io.github.rodolfobortolozo.shopfacil.infrastructure.mapper.ClienteMapper;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.List;

@Component
public class ClienteRepositoryAdapter implements ClienteRepositoryPort<Cliente> {

    private final ClienteRepository clienteRepository;

    private final ClienteMapper clienteMapper;

    public ClienteRepositoryAdapter(ClienteRepository clienteRepository, ClienteMapper clienteMapper) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }


    @Override
    public Cliente salvar(Cliente cliente) {
        ClienteEntity clienteEntity = clienteRepository.salvar(clienteMapper.domainToEntity(cliente));
        return clienteMapper.entityToDomain(clienteEntity);
    }

    @Override
    public Cliente buscarPorId(Serializable id) {
        ClienteEntity clienteEntity = clienteRepository.buscarPorId(id);
        return clienteMapper.entityToDomain(clienteEntity);
    }

    @Override
    public List<Cliente> listarTodos() {
        return clienteRepository.buscarTodos().stream()
                .map(clienteMapper::entityToDomain)
                .toList();
    }

    @Override
    public Cliente atualizar(Serializable id, Cliente cliente) {
        ClienteEntity clienteEntity = clienteRepository.atualizar(id, clienteMapper.domainToEntity(cliente));
        return clienteMapper.entityToDomain(clienteEntity);
    }

    @Override
    public void deletarPorId(Serializable id) {
        clienteRepository.deletarPorId(id);
    }
}
