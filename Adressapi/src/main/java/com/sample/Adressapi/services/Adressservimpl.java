package com.sample.Adressapi.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sample.Adressapi.Repos.Adressrepo;
import com.sample.Adressapi.models.Adressess;

@Service
public class Adressservimpl implements adressserv {
	@Autowired
	Adressrepo repo;

	@Override
	public Adressess getAdressDetailsByEmpId(int empid) {
		// TODO Auto-generated method stub
		return repo.findByEmpid(empid);
	}

}
