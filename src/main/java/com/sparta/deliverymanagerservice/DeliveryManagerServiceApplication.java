package com.sparta.deliverymanagerservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class DeliveryManagerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DeliveryManagerServiceApplication.class, args);
    }

}
