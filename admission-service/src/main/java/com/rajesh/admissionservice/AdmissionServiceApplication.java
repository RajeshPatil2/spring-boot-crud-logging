package com.rajesh.admissionservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//EnableEurekaClient 
//➡️ Mhanje Spring Boot 3.x + Spring Cloud latest (2023.x / 2025.x) pasun @EnableEurekaClient annotation remove jhala ahe.
public class AdmissionServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AdmissionServiceApplication.class, args);
        System.out.println("Admission Service Application starts...!!");
    }
}
