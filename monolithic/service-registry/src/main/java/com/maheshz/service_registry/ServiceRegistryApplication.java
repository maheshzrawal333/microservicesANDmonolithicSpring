package com.maheshz.service_registry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * The Service Registry (Discovery Server) for the Microservices ecosystem.
 * This service acts as a "Phonebook" where every other microservice
 * (Quiz, Question, etc.) registers its network location (IP and Port).
 * * @SpringBootApplication: Standard annotation to mark this as a Spring Boot project.
 * @EnableEurekaServer: This is the critical annotation. it triggers the
 * configuration to turn this specific Spring Boot application into a
 * Netflix Eureka Discovery Server.
 */
@SpringBootApplication
@EnableEurekaServer
public class ServiceRegistryApplication {

	/**
	 * The main method to launch the Eureka Server.
	 * * Once this is running, you can monitor the status of all your
	 * microservices by visiting the Eureka Dashboard in your browser.
	 * URL: http://localhost:8761/
	 * * @param args Command line arguments
	 */
	public static void main(String[] args) {
		// Starts the Spring application context and the Eureka Dashboard
		SpringApplication.run(ServiceRegistryApplication.class, args);
	}
}