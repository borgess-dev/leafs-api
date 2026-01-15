package com.codice.leafs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration;

@SpringBootApplication
public class LeafsApplication {

	public static void main(String[] args) {
		SpringApplication.run(LeafsApplication.class, args);
	}

}
