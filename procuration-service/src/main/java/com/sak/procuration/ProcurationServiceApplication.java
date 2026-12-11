package com.sak.procuration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ProcurationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProcurationServiceApplication.class, args);
	}

}
