package com.sample.employees.models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class EmployeeResponse {
	private int id;
	private String name;
	private int age;
	private String designation;
	private String location;
	private Adressresponse address;

}
