package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class DemoApplication {

    private static final Logger logger =
            LoggerFactory.getLogger(DemoApplication.class);

    @PostConstruct
    public void init() {
        logger.info("application start");
    }

    public static void main(String[] args) {
        logger.info("application execute");
        SpringApplication.run(DemoApplication.class, args);
    }
}
