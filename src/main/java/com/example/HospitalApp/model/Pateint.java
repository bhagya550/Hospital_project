package com.example.HospitalApp.model;


import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
@Table(name="pateint")
public class Pateint 
{

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private long id;

@Column(name="First_name")
private String name;

@Column(name="age")
private String age;

@Column(name="gender")
private String gender;

}
