package com.contractflow.platform.u202411402;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Main entry point for the CatchUp Platform Spring Boot application.
 * Enables JPA auditing support for auditing entity fields.
 *
 * @since 1.0
 */
@EnableJpaAuditing
@SpringBootApplication
public class Pc212242u202411402Application {

    public static void main(String[] args) {
        SpringApplication.run(Pc212242u202411402Application.class, args);
    }

}
