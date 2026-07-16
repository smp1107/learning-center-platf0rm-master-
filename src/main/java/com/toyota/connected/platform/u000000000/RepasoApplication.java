package com.toyota.connected.platform.u000000000;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Main entry point for the Toyota Connected Services Platform API.
 *
 * @author Sebastian
 */
@EnableJpaAuditing
@SpringBootApplication
public class RepasoApplication {

    /**
     * Starts the Spring Boot application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(RepasoApplication.class, args);
    }

}
