package com.example.SpringRestProjectWithEmployee.dto;

import java.time.LocalDate;

import com.example.SpringRestProjectWithEmployee.entity.Employee.Department;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode
public class EmployeeDto {

	private Long id;
	private String firstName;
	private String lastName;
	private String email;
	private String phoneNumber;
	private Integer age;
	private LocalDate localDate;
	private Department department;

	// all this getters,setters,constructor all are comes under @Getter,@Setter,@AllArgsConstructor,@NoArgsConstructor

	/*
	 * public Long getId() { return id; }
	 * 
	 * public void setId(Long id) { this.id = id; }
	 * 
	 * public String getFirstName() { return firstName; }
	 * 
	 * public void setFirstName(String firstName) { this.firstName = firstName; }
	 * 
	 * public String getLastName() { return lastName; }
	 * 
	 * public void setLastName(String lastName) { this.lastName = lastName; }
	 * 
	 * public String getEmail() { return email; }
	 * 
	 * public void setEmail(String email) { this.email = email; }
	 * 
	 * public String getPhoneNumber() { return phoneNumber; }
	 * 
	 * public void setPhoneNumber(String phoneNumber) { this.phoneNumber =
	 * phoneNumber; }
	 * 
	 * public Integer getAge() { return age; }
	 * 
	 * public void setAge(Integer age) { this.age = age; }
	 * 
	 * public LocalDate getLocalDate() { return localDate; }
	 * 
	 * public void setLocalDate(LocalDate localDate) { this.localDate = localDate; }
	 * 
	 * public Department getDepartment() { return department; }
	 * 
	 * public void setDepartment(Department department) { this.department =
	 * department; }
	 * 
	 * public EmployeeDto(String firstName, String lastName, String email, String
	 * phoneNumber, Integer age, LocalDate localDate, Department department) {
	 * super(); this.firstName = firstName; this.lastName = lastName; this.email =
	 * email; this.phoneNumber = phoneNumber; this.age = age; this.localDate =
	 * localDate; this.department = department; }
	 * 
	 * public EmployeeDto() { super(); }
	 */
}
