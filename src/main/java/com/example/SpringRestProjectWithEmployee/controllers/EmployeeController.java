package com.example.SpringRestProjectWithEmployee.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringRestProjectWithEmployee.dto.EmployeeDto;
import com.example.SpringRestProjectWithEmployee.dto.EmployeeDtoMapper;
import com.example.SpringRestProjectWithEmployee.dto.EmployeeDtoRequest;
import com.example.SpringRestProjectWithEmployee.dto.EmployeeDtoResponse;
import com.example.SpringRestProjectWithEmployee.entity.Employee;
import com.example.SpringRestProjectWithEmployee.exceptions.BadRequestException;
import com.example.SpringRestProjectWithEmployee.exceptions.ResourceNotFoundException;
import com.example.SpringRestProjectWithEmployee.repository.EmployeeRepository;
import com.example.SpringRestProjectWithEmployee.service.EmployeeService;

import jakarta.validation.Valid;

//3
@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    @Autowired
	private EmployeeService employeeService;

	@PostMapping
	public ResponseEntity<EmployeeDtoResponse> create(@Valid @RequestBody EmployeeDtoRequest empDto) throws BadRequestException
	{
		//below all are of record DTO...which can be used in assessment
		/*
		 * Employee emp=new Employee(); emp.setAge(empDto.age());
		 * emp.setFirstName(empDto.firstName()); emp.setLastName(empDto.lastName());
		 * emp.setEmail(empDto.email()); emp.setDepartment(empDto.department());
		 * emp.setLocalDate(empDto.localDate());
		 * emp.setPhoneNumber(empDto.phoneNumber());
		 */
		//Employee emp=EmployeeDtoMapper.toEntity(empDto);
		EmployeeDtoResponse savedEmployee=employeeService.create(empDto).getBody();
		
		//EmployeeDto employeeDto=EmployeeDtoMapper.todto(savedEmployee);
		return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
		
		//return employeeService.create(emp);
	}
	
	@GetMapping("/{id}")     // http://localhost:8093/api/employee/2
	public ResponseEntity<EmployeeDtoResponse> getEmployeeById(@PathVariable long id) throws ResourceNotFoundException
	{
		EmployeeDtoResponse dtoResponse=employeeService.getEmployee(id);
		//convert entity->DTO
		//EmployeeDto dto=EmployeeDtoMapper.todto(employee);
		return ResponseEntity.ok(dtoResponse);
		//return employeeService.getEmployee(id);
	}
	
	@GetMapping    //it is not required to add path
	// http://localhost:8093/api/employee?id=3
	public ResponseEntity<EmployeeDtoResponse> getEmployeeByRequestParamId(@RequestParam("id") long id) throws ResourceNotFoundException
	{
		EmployeeDtoResponse employeeDtoResponse=employeeService.getEmployee(id);
		//convert entity->DTO
		//EmployeeDto dto=EmployeeDtoMapper.todto(employee);
		return ResponseEntity.ok(employeeDtoResponse);
		//return employeeService.getEmployee(id);
	}
	
	@DeleteMapping   //DELETE - http://localhost:8093/api/employee?id=3
	public ResponseEntity<Void> deleteEmployeeById(@RequestParam("id") long id) throws ResourceNotFoundException{
		//if emp id exists then it deletes the id and return (204 No content) else throw employee not found exception
		if(employeeService.getEmployee(id)!=null) {
			return ResponseEntity.notFound().build();
			
		}
		employeeService.deleteEmployee(id);
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("/listAll")    //http://localhost:8093/api/employee/listAll    => GET
	public ResponseEntity<List<EmployeeDto>> getAllEmployee(){
		List<Employee> employee=employeeService.listAllEmployee();
		//EmployeeDto dto=EmployeeDtoMapper.todto(employee.get(0));
		
		//convert List<Entity> -> List<DTO>
		List<EmployeeDto> employeeDto=employee.stream()
				.map(EmployeeDtoMapper::todto)
				.collect(Collectors.toList());
		return ResponseEntity.ok(employeeDto);
	}
	
	@PutMapping("/updateEmployee/{employeeId}")   //http://localhost:8093/api/employee/updateEmployee/5  => PUT
	public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable long employeeId,@RequestBody EmployeeDto receiveData) throws ResourceNotFoundException {
		//Employee updatedEmployee=employeeService.updateEmployee(employeeId, receiveData);
		
		//convert DTO -> Entity
		Employee receivedEntity=EmployeeDtoMapper.toEntity(receiveData);
		
		//perform update
		Employee updatedEmployee=employeeService.updateEmployee(employeeId, receivedEntity);
		
		//convert back entity -> DTO
		EmployeeDto updatedDto=EmployeeDtoMapper.todto(updatedEmployee);
		return ResponseEntity.ok(updatedDto);
	}
}


