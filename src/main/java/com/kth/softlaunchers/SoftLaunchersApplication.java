package com.kth.softlaunchers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

//@SpringBootApplication(exclude = SecurityAutoConfiguration.class) // Disable default security configuration
@SpringBootApplication // Disable default security configuration
public class SoftLaunchersApplication {

    public static void main(String[] args) {
        SpringApplication.run(SoftLaunchersApplication.class, args);
    }

}
