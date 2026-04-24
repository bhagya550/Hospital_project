package com.example.HospitalApp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class Appoinment
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long ID;
	private long pateintID;
	private long DOCID;
	private double date;
	private String status;
	
	
	

}


