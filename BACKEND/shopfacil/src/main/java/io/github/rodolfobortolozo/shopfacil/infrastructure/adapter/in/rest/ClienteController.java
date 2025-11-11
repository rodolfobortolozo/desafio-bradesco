package io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.in.rest;

import io.github.rodolfobortolozo.shopfacil.application.port.usecase.ClienteUseCaseImp;
import io.github.rodolfobortolozo.shopfacil.domain.model.Cliente;
import io.github.rodolfobortolozo.shopfacil.infrastructure.dto.ClienteDTO;
import io.github.rodolfobortolozo.shopfacil.infrastructure.mapper.ClienteMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    private final ClienteUseCaseImp clienteUseCaseImp;
    private final ClienteMapper clienteMapper;


    public ClienteController(ClienteUseCaseImp clienteUseCaseImp, ClienteMapper clienteMapper) {
        this.clienteUseCaseImp = clienteUseCaseImp;
        this.clienteMapper = clienteMapper;
    }

    @PostMapping
    public ClienteDTO cadastrarCliente(@RequestBody ClienteDTO clienteDTO) {
        Cliente cliente = clienteMapper.dtoToDomain(clienteDTO);
        return  clienteMapper.domainToDTO(clienteUseCaseImp.cadastrarCliente(cliente));
    }

    @PutMapping("/{id}")
    public ClienteDTO atualizarCliente(@PathVariable Long id, @RequestBody ClienteDTO clienteDTO) {
        Cliente cliente = clienteMapper.dtoToDomain(clienteDTO);
        return clienteMapper.domainToDTO(clienteUseCaseImp.atualizar(id, cliente));
    }

    @GetMapping
    public List<ClienteDTO> listarClientes() {
        return clienteUseCaseImp.listarCliente().stream()
                .map(clienteMapper::domainToDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public ClienteDTO buscarPorId(@PathVariable Long id) {
        return clienteMapper.domainToDTO(clienteUseCaseImp.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        clienteUseCaseImp.deltarPorId(id);
    }

}
