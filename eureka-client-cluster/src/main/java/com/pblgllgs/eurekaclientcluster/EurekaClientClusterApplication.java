package com.pblgllgs.eurekaclientcluster;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class EurekaClientClusterApplication {

    public static void main(String[] args) {
        SpringApplication.run(EurekaClientClusterApplication.class, args);
    }

}
