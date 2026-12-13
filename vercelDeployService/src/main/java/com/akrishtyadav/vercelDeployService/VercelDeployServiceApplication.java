package com.akrishtyadav.vercelDeployService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class VercelDeployServiceApplication {

	public static void main(String[] args) {

		SpringApplication.run(VercelDeployServiceApplication.class, args);
	}

}
