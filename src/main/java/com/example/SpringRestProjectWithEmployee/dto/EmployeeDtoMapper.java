package com.example.SpringRestProjectWithEmployee.dto;

import com.example.SpringRestProjectWithEmployee.entity.Employee;

public class EmployeeDtoMapper {
	public static Employee toEntity(EmployeeDto dto) {
		if(dto==null) 
			return null;
		Employee emp=new Employee();
		emp.setAge(dto.getAge());
		emp.setFirstName(dto.getFirstName());
		emp.setLastName(dto.getLastName());
		emp.setEmail(dto.getEmail());
		emp.setDepartment(dto.getDepartment());
		emp.setLocalDate(dto.getLocalDate());
		emp.setPhoneNumber(dto.getPhoneNumber());
		return emp;
	}
	
	public static EmployeeDto todto(Employee employee) {
		if(employee==null) 
			return null;
		EmployeeDto empDto=new EmployeeDto();
		empDto.setId(employee.getId());
		empDto.setAge(employee.getAge());
		empDto.setFirstName(employee.getFirstName());
		empDto.setLastName(employee.getLastName());
		empDto.setEmail(employee.getEmail());
		empDto.setDepartment(employee.getDepartment());
		empDto.setLocalDate(employee.getLocalDate());
		empDto.setPhoneNumber(employee.getPhoneNumber());
		return empDto;
	}

}
