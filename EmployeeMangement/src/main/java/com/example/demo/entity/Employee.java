package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@NotBlank(message = "name is required")
	@Pattern(regexp="^(?=.*[a-z])(?=.*[A-Z])[A-Za-z]+( [A-Za-z]+){0,2}$" ,
	message ="name must contain lowercase and uppercase and maximum 3 words allowed")
	private String name;
	
	@Min(value = 18, message = "age must be atleast 18")
	@Max(value = 60, message = "age must be atmost 60")
	private int age;
	
	@NotBlank(message = "Designation is required")
    @Pattern(
        regexp = "PROG|MANG|TEST",
        message = "Designation must be one of PROG, MANG, TEST"
    )
	private String designation;
	
	private double salary;
	
	// Salary logic based on designation
    public static double calculateSalary(String designation) {
        switch (designation) {
            case "PROG":
                return 25000;
            case "MANG":
                return 30000;
            case "TEST":
                return 20000;
            default:
                return 0;
        }
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
	    return age;
	}

	public void setAge(int age) {
	    this.age = age;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
		this.salary = calculateSalary(designation);// keep salary in sync if designation changes
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
    
    
    
    
}
