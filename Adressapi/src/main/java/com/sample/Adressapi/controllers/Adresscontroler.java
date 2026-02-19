package com.sample.Adressapi.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.sample.Adressapi.models.Adressess;
import com.sample.Adressapi.models.Adressresponse;
import com.sample.Adressapi.services.adressserv;

@RestController
@RequestMapping("/address")
public class Adresscontroler {
	@Autowired
	adressserv serv;
	
	@GetMapping("/{id}")
	public ResponseEntity<Adressresponse> getAdress(@PathVariable int id)
	{
		Adressess  adr=serv.getAdressDetailsByEmpId(id);
		if (adr!=null) {
			Adressresponse adres=new Adressresponse();
			adres.setEmpid(adr.getEmpid());
			adres.setAddress1(adr.getAddress1());
			adres.setAddress2(adr.getAddress2());
			adres.setState(adr.getState());
			adres.setCity(adr.getCity());
			adres.setPincode(adr.getPincode());
			
			return ResponseEntity.ok(adres);
		}
		return ResponseEntity.notFound().build();
	}
	

}
