package com.jumbo.storelocator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class StorelocatorApplication {

	public static void main(String[] args) {
		SpringApplication.run(StorelocatorApplication.class, args);
	}

}
