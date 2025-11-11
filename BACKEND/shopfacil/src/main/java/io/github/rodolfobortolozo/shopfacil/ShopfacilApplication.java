package io.github.rodolfobortolozo.shopfacil;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ShopfacilApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShopfacilApplication.class, args);
	}

}
