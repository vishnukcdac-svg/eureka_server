package com.eureka_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
// @EnableEurekaServer
//  this EnableEurekaServer tell the application that it is a Eureka Server
@EnableEurekaServer  /// @EnableEurekaServer is a Spring Cloud annotation that enables Eureka Server functionality in the application.
public class EurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaServerApplication.class, args);
	}

}
