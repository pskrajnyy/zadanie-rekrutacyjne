package com.nbp.task.nbp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class NbpTaskApplication {

	public static void main(String[] args) {
		SpringApplication.run(NbpTaskApplication.class, args);
	}

}
