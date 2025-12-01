package com.example.SpringRestProjectWithEmployee.dto;

import java.time.LocalDate;

import com.example.SpringRestProjectWithEmployee.entity.Employee.Department;

//DTO => constructors,getters,setters are available in this
public record EmployeeRecordDto(Long id,String firstName,String lastName,String email,String phoneNumber,Integer age,
		LocalDate localDate,Department department) {
	
}
