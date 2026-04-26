package com.maheshz.quiz_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Main Entry Point for the Quiz Microservice.
 * * @SpringBootApplication: A convenience annotation that enables:
 * 1. Auto-Configuration: Sets up Spring based on classpath dependencies.
 * 2. Component Scan: Looks for Controllers, Services, and DAOs in this package.
 * 3. Configuration: Allows registration of extra beans in the context.
 * * @EnableFeignClients:
 * This is a crucial Microservices annotation. It tells Spring Cloud to scan
 * for interfaces decorated with @FeignClient and generate the implementation
 * needed to perform Inter-Service Communication (REST calls to Question-Service).
 */
@SpringBootApplication
@EnableFeignClients
public class QuizServiceApplication {

	/**
	 * The main method to bootstrap the Quiz Microservice.
	 * * Role in Ecosystem:
	 * - Starts the Quiz-Service on its assigned port (e.g., 8083).
	 * - Registers the service with Eureka Discovery Server.
	 * - Activates the Feign Client infrastructure to allow communication
	 * with the 'question-service'.
	 * * @param args Command line arguments
	 */
	public static void main(String[] args) {
		// Launches the Spring Boot application environment
		SpringApplication.run(QuizServiceApplication.class, args);
	}

}