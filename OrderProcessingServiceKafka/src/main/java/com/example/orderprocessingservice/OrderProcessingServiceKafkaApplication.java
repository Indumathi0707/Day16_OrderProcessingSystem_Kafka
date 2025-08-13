package com.example.orderprocessingservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class OrderProcessingServiceKafkaApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderProcessingServiceKafkaApplication.class, args);
	}

}
