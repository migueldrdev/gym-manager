package dev.migueldr.gym_console_manager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GymConsoleManagerApplication {

	private static final Logger logger = LoggerFactory.getLogger(GymConsoleManagerApplication.class);

	static void main(String[] args) {
		logger.info("Iniciando la aplicación Gym Console Manager...");
		// Arranca la aplicación Spring Boot
		// ConsoleRunner se ejecutará automáticamente porque implementa CommandLineRunner
		SpringApplication.run(GymConsoleManagerApplication.class, args);
		logger.info("Aplicación Gym Console Manager iniciada con éxito.");
	}

}
