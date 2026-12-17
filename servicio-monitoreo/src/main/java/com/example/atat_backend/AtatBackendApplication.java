package com.example.atat_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class AtatBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(AtatBackendApplication.class, args);
	}

}
