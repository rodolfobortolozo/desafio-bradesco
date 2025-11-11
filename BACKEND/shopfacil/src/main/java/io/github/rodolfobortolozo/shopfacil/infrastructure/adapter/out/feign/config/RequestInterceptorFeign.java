package io.github.rodolfobortolozo.shopfacil.infrastructure.adapter.out.feign.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class RequestInterceptorFeign implements RequestInterceptor {

    @Value("${app.shopfacil.pix-bradesco.autorization-token}")
    private String token;

    @Value("${app.shopfacil.pix-bradesco.url-api}")
    private String url;

    @Override
    public void apply(RequestTemplate requestTemplate) {
        if(requestTemplate.feignTarget().url().contains("bradesco")) {
            requestTemplate.header("Authorization", "Basic " + token);
        }
    }
}
