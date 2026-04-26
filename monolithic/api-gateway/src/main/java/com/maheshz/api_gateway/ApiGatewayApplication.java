package com.maheshz.api_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Entry Point for the API Gateway Service.
 * * Role in Architecture:
 * The API Gateway is a single entry point for all clients (Mobile/Web).
 * It handles request routing, API composition, and provides a layer of
 * security by hiding the internal microservice ports (8081, 8083, etc.).
 * * @SpringBootApplication: Enables Auto-Configuration, Component Scanning,
 * and Configuration for the Gateway.
 */
@SpringBootApplication
public class ApiGatewayApplication {

	/**
	 * The main method to launch the Gateway Service.
	 * * Logic:
	 * 1. Starts the Spring Cloud Gateway (built on Spring WebFlux).
	 * 2. Connects to the Eureka Service Registry to fetch the list of available services.
	 * 3. Becomes ready to route traffic on the assigned port (8765).
	 * * @param args Command line arguments
	 */
	public static void main(String[] args) {
		// Bootstraps the application and starts the internal Netty server
		SpringApplication.run(ApiGatewayApplication.class, args);
	}

}