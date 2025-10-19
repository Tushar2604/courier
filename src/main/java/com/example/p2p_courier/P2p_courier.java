package com.example.p2p_courier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;


@SpringBootApplication
@EnableAsync
public class P2p_courier {

	public static void main(String[] args) {
		SpringApplication.run(P2p_courier.class, args);
	}

}
