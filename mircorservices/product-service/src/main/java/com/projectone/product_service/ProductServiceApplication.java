package com.projectone.product_service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class ProductServiceApplication {

    @Value("${spring.data.mongodb.uri:NOT_FOUND}")
    private String mongoUri;

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }

    @PostConstruct
    public void checkMongoUri() {
        System.out.println("Mongo URI = " + mongoUri);
    }
}
