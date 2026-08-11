package com.example.URLShortener;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UrlShortenerApplication {
	// spring init --build=maven --java-version=17 --dependencies=web
	//  mvn spring-boot:run
	// package-by-feature
	
	public static void main(String[] args) {
		SpringApplication.run(UrlShortenerApplication.class, args);
	}

}
