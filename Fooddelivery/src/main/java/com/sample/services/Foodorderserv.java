package com.sample.services;

import java.util.List;

import com.sample.models.order;

public interface Foodorderserv {
	order Insert(order Order);
	order Update(order Order);
	List<order>getAllorders();
	order getById(int id);
	void Delete(int id);
	

}
