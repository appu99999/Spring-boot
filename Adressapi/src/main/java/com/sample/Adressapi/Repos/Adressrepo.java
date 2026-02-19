package com.sample.Adressapi.Repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sample.Adressapi.models.Adressess;
@Repository
public interface Adressrepo extends JpaRepository<Adressess, Integer> {
	Adressess findByEmpid(int empid);

}
