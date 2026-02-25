package com.myngo.ngo_eureka_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class NgoEurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(NgoEurekaServerApplication.class, args);
	}

}
