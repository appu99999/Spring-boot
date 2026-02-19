package com.sample.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Testcontroller {
	@GetMapping("/")
    public String Sample() {
	return("hey user welcome");
	
 }
	@GetMapping("/test")// each end point schould have diferent vals
	public ResponseEntity<String> TestCode(){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("bad Request");
		
	}
	
}

