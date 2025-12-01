package com.example.SpringRestProjectWithEmployee.dto;

import java.time.LocalDate;

import com.example.SpringRestProjectWithEmployee.entity.Employee.Department;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDtoResponse {
	private Long id;
	private String firstName;
	private String lastName;
	private String email;
	private String phoneNumber;
	private Integer age;
	private LocalDate localDate;
	private Department department;

}
