package io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.in.rest;

import io.github.rodolfobortolozo.shopfacil.application.port.usecase.PedidoUseUseCaseImp;
import io.github.rodolfobortolozo.shopfacil.domain.model.Pedido;
import io.github.rodolfobortolozo.shopfacil.infrastructure.dto.PedidoDTO;
import io.github.rodolfobortolozo.shopfacil.infrastructure.mapper.PedidoMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedido")
public class PedidoController {

    private final PedidoUseUseCaseImp pedidoUseCaseImp;
    private final PedidoMapper pedidoMapper;

    public PedidoController(PedidoUseUseCaseImp pedidoUseCaseImp, PedidoMapper pedidoMapper) {
        this.pedidoUseCaseImp = pedidoUseCaseImp;
        this.pedidoMapper = pedidoMapper;
    }

    @PostMapping
    public PedidoDTO cadastrarPedido(@RequestBody PedidoDTO pedidoDTO) {
        Pedido pedido = pedidoMapper.dtoToDomain(pedidoDTO);
        return pedidoMapper.domainToDto(pedidoUseCaseImp.criarPedido(pedido));
    }

    @GetMapping
    public List<PedidoDTO> listarPedidos() {
        return pedidoUseCaseImp.listarPedidos().stream()
                .map(pedidoMapper::domainToDto)
                .toList();
    }

    @GetMapping("finalizar/{id}")
    public ResponseEntity<?> finalizarPedido(@PathVariable Long id){
        return ResponseEntity.ok(pedidoUseCaseImp.finalizarPedido(id));
    }
}
