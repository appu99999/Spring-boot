package com.sample.Adressapi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;


public class Appconfig {
	@Bean
	public RestTemplate getRestObj() {
		return new RestTemplate();
		
	}

}
