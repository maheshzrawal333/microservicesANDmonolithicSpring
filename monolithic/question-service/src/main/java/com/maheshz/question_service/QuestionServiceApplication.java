package com.maheshz.question_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Entry Point for the Question Microservice.
 * * @SpringBootApplication: A target-level annotation that simplifies configuration.
 * It is a combination of:
 * 1. @EnableAutoConfiguration: Enables Spring Boot's auto-config mechanism (e.g., setting up Hibernate
 * automatically because PostgreSQL is on the classpath).
 * 2. @ComponentScan: Scans the 'com.maheshz.question_service' package for @RestController,
 * @Service, and @Repository beans.
 * 3. @Configuration: Allows the registration of extra beans or additional configuration classes.
 */
@SpringBootApplication
public class QuestionServiceApplication {

	/**
	 * The main method responsible for launching the microservice.
	 * * In a Microservices architecture:
	 * - This service runs independently of the Quiz Service.
	 * - Upon startup, if the Eureka Client dependency is present, this service
	 * will automatically attempt to register itself with the Discovery Server.
	 * * @param args Command line arguments
	 */
	public static void main(String[] args) {
		// Initializes the Spring context and starts the embedded web server (Tomcat/Netty)
		SpringApplication.run(QuestionServiceApplication.class, args);
	}

}