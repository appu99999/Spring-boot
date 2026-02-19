package com.sample.employees.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sample.employees.models.Employees;
@Repository
public interface Employeesrepo extends JpaRepository<Employees, Integer> {

}
