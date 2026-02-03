package com.example.ZipImport;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ZipImportApplication {

	public static void main(String[] args) {
		SpringApplication.run(ZipImportApplication.class, args);
	}

}
