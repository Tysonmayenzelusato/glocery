package com.glocery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GloceryApplication {

    public static void main(String[] args) {
        SpringApplication.run(GloceryApplication.class, args);
        
        
        System.out.println("Database connected successifully");
    }

}