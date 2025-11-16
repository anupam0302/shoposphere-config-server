package com.shoposhphere;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class ShoposphereConfigServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShoposphereConfigServerApplication.class, args);
	}

}
