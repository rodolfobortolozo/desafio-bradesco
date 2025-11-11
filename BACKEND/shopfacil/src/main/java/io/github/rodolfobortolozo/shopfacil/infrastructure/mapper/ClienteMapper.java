package io.github.rodolfobortolozo.shopfacil.infrastructure.mapper;

import io.github.rodolfobortolozo.shopfacil.domain.model.Cliente;
import io.github.rodolfobortolozo.shopfacil.domain.model.Endereco;
import io.github.rodolfobortolozo.shopfacil.infrastructure.dto.ClienteDTO;
import io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.jpa.Entity.ClienteEntity;
import io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.jpa.Entity.EnderecoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Mappings;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ClienteMapper {

    @Mappings({ @Mapping(target = "endereco", expression = "java(entityEnderecoDomain(clienteEntity.getEndereco()))") })
    Cliente entityToDomain (ClienteEntity clienteEntity);

    @Mappings({ @Mapping(target = "endereco", expression = "java(enderecoToEntity(cliente))") })
    ClienteEntity domainToEntity (Cliente cliente);

    @Mappings({ @Mapping(target = "endereco", expression = "java(dtoToEnderecoDomain(clienteDTO))") })
    Cliente dtoToDomain (ClienteDTO clienteDTO);

    default ClienteDTO domainToDTO (Cliente cliente) {
        return new ClienteDTO(cliente.getId(),
                cliente.getNome(),
                cliente.getDocumento(),
                cliente.getEndereco().getCep(),
                cliente.getEndereco().getLogradouro(),
                cliente.getEndereco().getNumero(),
                cliente.getEndereco().getBairro(),
                cliente.getEndereco().getCidade(),
                cliente.getEndereco().getUf()
        );
    }

    default Endereco dtoToEnderecoDomain (ClienteDTO clienteDTO) {
        return Endereco.builder()
                .cep(clienteDTO.cep())
                .uf(clienteDTO.uf())
                .cidade(clienteDTO.cidade())
                .bairro(clienteDTO.bairro())
                .logradouro(clienteDTO.logradouro())
                .numero(clienteDTO.numero())
                .build();
    }

    default EnderecoEntity enderecoToEntity (Cliente cliente) {
        return EnderecoEntity.builder()
                .cep(cliente.getEndereco().getCep())
                .uf(cliente.getEndereco().getUf())
                .cidade(cliente.getEndereco().getCidade())
                .bairro(cliente.getEndereco().getBairro())
                .logradouro(cliente.getEndereco().getLogradouro())
                .numero(cliente.getEndereco().getNumero())
                .build();
    }

    default Endereco entityEnderecoDomain (EnderecoEntity enderecoEntity) {
        return Endereco.builder()
                .cep(enderecoEntity.getCep())
                .uf(enderecoEntity.getUf())
                .cidade(enderecoEntity.getCidade())
                .bairro(enderecoEntity.getBairro())
                .logradouro(enderecoEntity.getLogradouro())
                .numero(enderecoEntity.getNumero())
                .build();
    }


}
