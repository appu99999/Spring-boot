package com.sample.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sample.models.order;
import com.sample.repos.Foodorderrep;
@Service
public class foodordersrvimpl implements Foodorderserv {
@Autowired
Foodorderrep repo;
	@Override
	public order Insert(order Order) {
		// TODO Auto-generated method stub
		return repo.save(Order);
	}

	@Override
	public order Update(order Order) {
		// TODO Auto-generated method stub
		return repo.save(Order);
	}

	@Override
	public List<order> getAllorders() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public order getById(int id) {
		// TODO Auto-generated method stub
		return repo.findById(id).get();
	}

	@Override
	public void Delete(int id) {
		repo.deleteById(id);

	}

}
