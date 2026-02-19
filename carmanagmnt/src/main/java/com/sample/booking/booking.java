package com.sample.booking;

import com.sample.models.orderStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name="cardetails")

public class booking {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY);
	private int id;
	private String model;
	private String regnumber;
	private String ownername;
	private double rentfair;
	@Enumerated(EnumType.STRING)
	private avilabilitystatus curntstatus;

}
