package com.example.SpringRestProjectWithEmployee.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.example.SpringRestProjectWithEmployee.dto.EmployeeDtoRequest;
import com.example.SpringRestProjectWithEmployee.dto.EmployeeDtoResponse;
import com.example.SpringRestProjectWithEmployee.entity.Employee;
import com.example.SpringRestProjectWithEmployee.exceptions.BadRequestException;
import com.example.SpringRestProjectWithEmployee.exceptions.ResourceNotFoundException;
import com.example.SpringRestProjectWithEmployee.repository.EmployeeRepository;

//4 - business logic

@Service
public class EmployeeService implements IEmployeeService{
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<EmployeeDtoResponse> create(EmployeeDtoRequest employeeDto) throws BadRequestException
	{
		if(employeeDto.getEmail()!=null && employeeRepository.existsByEmailIgnoreCase(employeeDto.getEmail())) 
		{
			throw new BadRequestException("Email already exists: "+employeeDto.getEmail());
		}
		
		//return new ResponseEntity<Employee>(savedEmployee,HttpStatus.CREATED);
		//return employeeRepository.save(employee);
		
		//DTO->Entity
		Employee employee=modelMapper.map(employeeDto, Employee.class);
		Employee savedEmployee=employeeRepository.save(employee);
		return new ResponseEntity<EmployeeDtoResponse>(modelMapper.map(savedEmployee, EmployeeDtoResponse.class),HttpStatus.CREATED);

	}
	
	public EmployeeDtoResponse getEmployee(long empId) throws ResourceNotFoundException 
	//http://localhost:8093/api/employee/listAll
	//this will print OK if it display all records
	{
		//return employeeRepository.findById(empId).orElseThrow(()->new ResourceNotFoundException("Id : "+empId+" not found"));
		
		/*
		 * Employee employee=employeeRepository.findById(empId). orElseThrow(()->new
		 * ResourceNotFoundException("Id : "+empId+" not found"));
		 * 
		 * return new ResponseEntity<Employee>(employee,HttpStatus.OK); //alternative of
		 * above line
		 */	
		
		return employeeRepository.findById(empId)
				.map(e->modelMapper.map(e, EmployeeDtoResponse.class)).orElseThrow(()->new ResourceNotFoundException("Id:"+empId+" not found/present"));
	}
	
	public void deleteEmployee(long empId) throws ResourceNotFoundException{
		employeeRepository.findById(empId).orElseThrow(() -> 
		new ResourceNotFoundException("Id: " + empId + "not found/present!" ));
		
		employeeRepository.deleteById(empId);
	}

	@Override
	public List<Employee> listAllEmployee() {
		return (List<Employee>) employeeRepository.findAll();
	}

	@Override
	public Employee updateEmployee(long empId, Employee employee) throws ResourceNotFoundException{
		Employee existingEmployee=employeeRepository.findById(empId).orElseThrow(()->new ResourceNotFoundException("Id : "+empId+" not found"));
		
		existingEmployee.setId(empId);
		existingEmployee.setAge(employee.getAge());
		existingEmployee.setDepartment(employee.getDepartment());
		existingEmployee.setEmail(employee.getEmail());
		existingEmployee.setFirstName(employee.getFirstName());
		existingEmployee.setLastName(employee.getLastName());
		existingEmployee.setLocalDate(employee.getLocalDate());
		existingEmployee.setPhoneNumber(employee.getPhoneNumber());
		
		employeeRepository.save(existingEmployee);
		
		return existingEmployee;
		
		
	}

}
