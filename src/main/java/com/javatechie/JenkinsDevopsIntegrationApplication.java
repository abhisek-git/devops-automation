package com.javatechie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class JenkinsDevopsIntegrationApplication {

    @GetMapping
    public String welcomeMessage() {
        return "Welcome to JenkinsDevopsIntegration to build and push the image to docker hub";
    }

    public static void main(String[] args) {
        SpringApplication.run(JenkinsDevopsIntegrationApplication.class, args);
    }

}
