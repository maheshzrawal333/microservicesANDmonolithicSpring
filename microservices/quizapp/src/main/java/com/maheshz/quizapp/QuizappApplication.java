package com.maheshz.quizapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The Main Entry Point for the Quiz Application.
 * * @SpringBootApplication is a convenience annotation that adds all of the following:
 * 1. @Configuration: Tags the class as a source of bean definitions.
 * 2. @EnableAutoConfiguration: Tells Spring Boot to start adding beans based on classpath settings.
 * 3. @ComponentScan: Tells Spring to look for other components, configurations, and services
 * in the 'com.maheshz.quizapp' package.
 */
@SpringBootApplication
public class QuizappApplication {

	/**
	 * The main method uses Spring Boot's SpringApplication.run() method to launch the application.
	 * * Inside this method:
	 * - The Spring ApplicationContext is initialized.
	 * - An embedded servlet container (Tomcat/Netty) is started.
	 * - CommandLineRunner beans are executed.
	 * * @param args command line arguments passed during startup
	 */
	public static void main(String[] args) {
		// Launches the Spring Boot application environment
		SpringApplication.run(QuizappApplication.class, args);
	}

}