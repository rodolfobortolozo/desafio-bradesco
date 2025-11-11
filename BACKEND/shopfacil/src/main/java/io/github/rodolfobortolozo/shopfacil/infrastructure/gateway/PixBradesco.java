package io.github.rodolfobortolozo.shopfacil.infrastructure.gateway;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.FeignException;
import io.github.rodolfobortolozo.shopfacil.application.port.out.PagamentoPixPort;
import io.github.rodolfobortolozo.shopfacil.domain.exception.BusinessException;
import io.github.rodolfobortolozo.shopfacil.domain.model.Endereco;
import io.github.rodolfobortolozo.shopfacil.domain.model.Pedido;
import io.github.rodolfobortolozo.shopfacil.domain.model.RetornoPagamento;
import io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.feign.TransacaoBradescoPIX;
import io.github.rodolfobortolozo.shopfacil.infrastructure.dto.pixbradesco.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class PixBradesco implements PagamentoPixPort {

    private final TransacaoBradescoPIX transacaoBradescoPIX;

    @Value("${app.shopfacil.pix-bradesco.merchant-id}")
    private String merchantId;

    @Value("${app.shopfacil.pix-bradesco.meio-pagamento}")
    private String meioPagamento;

    @Value("${app.shopfacil.pix-bradesco.expiracao}")
    private String expiracao;

    @Value("${app.shopfacil.pix-bradesco.formato}")
    private Long formato;



    public PixBradesco(TransacaoBradescoPIX transacaoBradescoPIX) {
        this.transacaoBradescoPIX = transacaoBradescoPIX;
    }

    @Override
    public RetornoPagamento pagar(Pedido pedido) {

        try{
            TransacaoPixDTO transacaoPixDTO = new TransacaoPixDTO(merchantId,meioPagamento,toPixDTO(pedido),toCompradorDTO(pedido),"","","");

            var retorno = transacaoBradescoPIX.transacaoPIXBradesco(transacaoPixDTO);

            RetornoPagamento retPix = new RetornoPagamento();
            retPix.setToken(retorno.getBody().pix().token());
            retPix.setUrlAcesso(retorno.getBody().pix().urlAcesso());
            retPix.setBase64QrCode(retorno.getBody().pix().base64QrCode());
            retPix.setTextoQrCode(retorno.getBody().pix().textoQrCode());


            return retPix;

        }catch (FeignException e){

            ObjectMapper mapper = new ObjectMapper();
            mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            RetornoTransacaoPIX retorno = null;

            try {
                retorno = mapper.readValue(e.contentUTF8(), RetornoTransacaoPIX.class);
            } catch (JsonProcessingException ex) {
                throw new RuntimeException(ex);
            }
            throw new BusinessException(retorno.status().codigo() + " - "+ retorno.status().mensagem(), retorno.status().codigo());
        }

    }

    private PedidoPixDTO toPixDTO(Pedido pedido){

        return new PedidoPixDTO(
                        pedido.getId().toString(),
                        pedido.getTotalPedido().multiply(BigDecimal.valueOf(100)) .longValue(),
                        "Pedido #" + pedido.getId(),
                        expiracao,
                        formato
                );
    }

    private CompradorPixDTO toCompradorDTO(Pedido pedido){

        return new CompradorPixDTO(
                pedido.getCliente().getNome(),
                pedido.getCliente().getDocumento(),
                toEndCompradorDTO(pedido)
        );
    }

    private EnderecoCompradorDTO toEndCompradorDTO(Pedido pedido){

        Endereco endereco = pedido.getCliente().getEndereco();

        return new EnderecoCompradorDTO(
                endereco.getCep(),
                endereco.getLogradouro(),
                endereco.getNumero(),
                endereco.getBairro(),
                endereco.getCidade(),
                endereco.getUf()
        );
    }
}
