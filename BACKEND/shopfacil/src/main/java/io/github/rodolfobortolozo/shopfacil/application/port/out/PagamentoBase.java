package io.github.rodolfobortolozo.shopfacil.application.port.out;

import com.fasterxml.jackson.core.JsonProcessingException;
import io.github.rodolfobortolozo.shopfacil.domain.model.Pedido;
import io.github.rodolfobortolozo.shopfacil.domain.model.RetornoPagamento;

public interface PagamentoBase {

    RetornoPagamento pagar(Pedido pedido) throws JsonProcessingException;
}
