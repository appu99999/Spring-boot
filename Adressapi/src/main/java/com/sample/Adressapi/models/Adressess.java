package com.sample.Adressapi.models;

import jakarta.persistence.Column;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name="address")
public class Adressess {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int aid;
	private int empid;
	private String address1;
	private String address2;
	private String address3;
	private String city;
	private String state;
	private String pincode;
	

}
