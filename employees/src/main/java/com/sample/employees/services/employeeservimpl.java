package com.sample.employees.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sample.employees.models.Employees;
import com.sample.employees.repos.Employeesrepo;
@Service
public class employeeservimpl implements Employeeserv {
	@Autowired
	Employeesrepo repo;

	@Override
	public Employees getEmployeeDetailsById(int id) {
		return repo.findById(id).orElse (null);
	}

}
