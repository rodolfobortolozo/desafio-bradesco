package io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.in.rest;

import io.github.rodolfobortolozo.shopfacil.infrastructure.dto.pixbradesco.TransacaoPixDTO;
import io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.feign.TransacaoBradescoPIX;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transacao")
public class TransacaoPIXController {

    private final TransacaoBradescoPIX transacaoBradescoPIX;

    public TransacaoPIXController(TransacaoBradescoPIX transacaoBradescoPIX) {
        this.transacaoBradescoPIX = transacaoBradescoPIX;
    }

    @PostMapping
    public ResponseEntity<?> getTransacao(@RequestBody TransacaoPixDTO transacaoPixDTO) {
        return ResponseEntity.ok(transacaoBradescoPIX.transacaoPIXBradesco(transacaoPixDTO));
    }
}
