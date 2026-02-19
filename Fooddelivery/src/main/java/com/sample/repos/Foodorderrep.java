package com.sample.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sample.models.order;


@Repository
public interface Foodorderrep extends JpaRepository<order , Integer> {

}
