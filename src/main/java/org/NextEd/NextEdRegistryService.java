package org.NextEd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class NextEdRegistryService {
    public static void main(String[] args) {
        SpringApplication.run(NextEdRegistryService.class,args);
    }
}