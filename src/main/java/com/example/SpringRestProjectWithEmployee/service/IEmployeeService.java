package com.example.SpringRestProjectWithEmployee.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.example.SpringRestProjectWithEmployee.dto.EmployeeDtoRequest;
import com.example.SpringRestProjectWithEmployee.dto.EmployeeDtoResponse;
import com.example.SpringRestProjectWithEmployee.entity.Employee;
import com.example.SpringRestProjectWithEmployee.exceptions.BadRequestException;
import com.example.SpringRestProjectWithEmployee.exceptions.ResourceNotFoundException;

public interface IEmployeeService {
	
	public ResponseEntity<EmployeeDtoResponse> create(EmployeeDtoRequest employee) throws BadRequestException;
	public EmployeeDtoResponse getEmployee(long empId) throws ResourceNotFoundException;
	public void deleteEmployee(long empId) throws ResourceNotFoundException;
	
	public List<Employee> listAllEmployee();
	public Employee updateEmployee(long empId,Employee employee) throws ResourceNotFoundException;

}
