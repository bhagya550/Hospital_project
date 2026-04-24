package com.example.HospitalApp.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity

@Getter
@Setter
@Table(name="Doctors")
public class Doctor
{
	
	
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@jakarta.persistence.Id
	private long Id;
	private String Name;
	private String gender;
	private String Specality;
	

}
