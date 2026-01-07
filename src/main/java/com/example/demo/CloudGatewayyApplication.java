package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;

import reactor.core.publisher.Mono;

@SpringBootApplication
@EnableDiscoveryClient
public class CloudGatewayyApplication {

	public static void main(String[] args) {
		SpringApplication.run(CloudGatewayyApplication.class, args);
	}

	KeyResolver userKeySolver() {
		return exchange -> Mono.just("userKey");
	}
}
