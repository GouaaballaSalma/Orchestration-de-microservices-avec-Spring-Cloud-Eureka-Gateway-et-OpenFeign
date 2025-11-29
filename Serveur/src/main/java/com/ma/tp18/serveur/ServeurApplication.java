package com.ma.tp18.serveur;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class ServeurApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServeurApplication.class, args);
    }

}
