package com.sample.unittestdemo.testControllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import com.sample.unittestdemo.controllers.SampleController;

@WebMvcTest(SampleController.class)
public class SampleControllertest {
	@Autowired
	MockMvc mock;
	
	@Test
	void testGreet() throws Exception {
		mock.perform(get("/api/test"))
		.andExpect(status().isOk())//api ok test//
		.andExpect(content().string("Hello User!"));//content match test//
	}
	@Test
	void  getByidtest() throws Exception {
		mock.perform(get("/api/test/{id}",10))
		.andExpect(status().isOk())//api ok test//
		.andExpect(content().string("id Recieved:10"));
		
		
		
	}

}
