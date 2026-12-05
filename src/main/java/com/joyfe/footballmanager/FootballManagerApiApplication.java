package com.joyfe.footballmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class FootballManagerApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(FootballManagerApiApplication.class, args);
    }

}
