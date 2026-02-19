package com.sample.Adressapi.models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Adressresponse {
	
	private int empid;
	private String address1;
	private String address2;
	private String address3;
	private String city;
	private String state;
	private String pincode;

}
