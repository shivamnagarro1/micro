package com.accountmanagementservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AccountmanagementserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountmanagementserviceApplication.class, args);
	}

}
