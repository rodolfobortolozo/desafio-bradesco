package io.github.rodolfobortolozo.shopfacil.infrastructure.config;

import io.github.rodolfobortolozo.shopfacil.application.port.out.PagamentoPixPort;
import io.github.rodolfobortolozo.shopfacil.application.port.out.repository.ClienteRepositoryPort;
import io.github.rodolfobortolozo.shopfacil.application.port.out.repository.PedidoRepositoryPort;
import io.github.rodolfobortolozo.shopfacil.application.port.usecase.ClienteUseCaseImp;
import io.github.rodolfobortolozo.shopfacil.application.port.usecase.PedidoUseUseCaseImp;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfiguracaoBeanUseCase {

    @Bean
    public ClienteUseCaseImp clienteUseCaseImp(ClienteRepositoryPort clienteRepositoryPort) {
        return new ClienteUseCaseImp(clienteRepositoryPort);
    }

    @Bean
    public PedidoUseUseCaseImp pedidoUseCaseImp(PedidoRepositoryPort pedidoRepositoryPort, PagamentoPixPort pagamentoPixPort) {
        return new PedidoUseUseCaseImp(pedidoRepositoryPort, pagamentoPixPort);
    }
}
