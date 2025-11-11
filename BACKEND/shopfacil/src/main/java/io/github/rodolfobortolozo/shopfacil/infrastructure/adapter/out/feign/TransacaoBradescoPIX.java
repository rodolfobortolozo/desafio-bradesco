package io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.feign;


import io.github.rodolfobortolozo.shopfacil.infrastructure.dto.pixbradesco.RetornoTransacaoPIX;
import io.github.rodolfobortolozo.shopfacil.infrastructure.dto.pixbradesco.TransacaoPixDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@FeignClient(name = "transacaoPIXBradesco", url = "${app.shopfacil.pix-bradesco.url-api}")
public interface TransacaoBradescoPIX {

    @RequestMapping(method = RequestMethod.POST, value = "/transacao")
    ResponseEntity<RetornoTransacaoPIX> transacaoPIXBradesco(@RequestBody TransacaoPixDTO transacaoPixDTO);
}
