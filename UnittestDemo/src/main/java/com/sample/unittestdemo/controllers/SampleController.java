package com.sample.unittestdemo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class SampleController {
	
	@GetMapping
	public String Greet() {
		return "Hello Good to c!";
		
	}
	@GetMapping("/{id}")
	public String getByid(@PathVariable int id) {
		return "id Recieved:"+id;
	}

}
