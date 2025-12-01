package com.example.SpringRestProjectWithEmployee.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;


//1 
@Entity
@Table(name="employee1")
public class Employee {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message="Employee's first name can't be blank")
	@Column(name="first_name",nullable=false,length=50)
	private String firstName;
	
	@NotBlank(message="Employee's last name can't be blank")
	@Column(name="last_name",nullable=false,length=50)
	private String lastName;
	
	@Email(message="email should be valid")
	@Column(unique=true,nullable=false)
	private String email;
	
	@Pattern(regexp="\\d{10}$",message="Phone number must be of 10 digits")
	private String phoneNumber;
	
	@Min(value=18,message="Age must be atleast 18")
	@Max(value=60,message="Age can'be greater than 60")
	private Integer age;

	@Column(name="date_of_joining",nullable=false)
	private LocalDate localDate;
	
	@Enumerated(EnumType.STRING)  //we can add numbers also after string
	@Column(length=20,nullable=false)
	private Department department;
	
	public enum Department{HR,IT,FINANCE,SALES,ADMIN,MARKETING}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public LocalDate getLocalDate() {
		return localDate;
	}

	public void setLocalDate(LocalDate localDate) {
		this.localDate = localDate;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public Employee(@NotBlank(message = "Employee's first name can't be blank") String firstName,
			@NotBlank(message = "Employee's last name can't be blank") String lastName,
			@Email(message = "email should be valid") String email,
			@Pattern(regexp = "\\d{10}$", message = "Phone number must be of 10 digits") String phoneNumber,
			@Min(value = 18, message = "Age must be atleast 18") @Max(value = 60, message = "Age can'be greater than 60") Integer age,
			LocalDate localDate, Department department) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.age = age;
		this.localDate = localDate;
		this.department = department;
	}

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", email=" + email
				+ ", phoneNumber=" + phoneNumber + ", age=" + age + ", localDate=" + localDate + ", department="
				+ department + "]";
	}
	
	
}
