package com.sample.employees.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name="employees")

public class Employees {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY )
	@Column(name="empid")// as here we mentioned as id insted of empid
	private int id;
	private String name;
	private int age;
	private String designation;
	private String location;
	
	
	

}
