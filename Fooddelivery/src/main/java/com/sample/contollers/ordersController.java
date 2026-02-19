package com.sample.contollers;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sample.models.order;
import com.sample.services.Foodorderserv;

@RestController
@RequestMapping("/orders")
public class ordersController {
	@Autowired
	Foodorderserv serv;
	
	@PostMapping
	public ResponseEntity<order> AddNewOrder(@RequestBody order Order){
		order result=serv.Insert(Order);
		if(result!=null) {
			return ResponseEntity.ok(result);
		}
		return ResponseEntity.badRequest().build();
	}
	@GetMapping
	public ResponseEntity<List<order>> getAll(){
		return ResponseEntity.ok(serv.getAllorders());
	}
	@GetMapping("/{id}")
	public ResponseEntity<order> getById(@PathVariable int id){
		try {
		order result=serv.getById(id);
		if(result!=null) {
			return ResponseEntity.ok(result);
		}
		return ResponseEntity.notFound().build();
		}
		catch(Exception ex){
			return ResponseEntity.notFound().build();
		}
	}
	@PutMapping("/{id}")
	public ResponseEntity<order> UpdateOrder(@RequestBody order Order){
		order result=serv.Update(Order);
		if(result!=null) {
			return ResponseEntity.ok(result);
		}
		return ResponseEntity.badRequest().build();
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<String> Delete(@PathVariable int id){
		serv.Delete(id);
		return ResponseEntity.ok().build();
	}
	

}
