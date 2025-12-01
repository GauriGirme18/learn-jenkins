package com.example.SpringRestProjectWithEmployee.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringRestProjectWithEmployee.dto.CustomerDTO;
import com.example.SpringRestProjectWithEmployee.entity.Customer;
import com.example.SpringRestProjectWithEmployee.service.CustomerService;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;
	
	@PostMapping
	public ResponseEntity<CustomerDTO> saveCustomer(@RequestBody CustomerDTO customer) {
		Customer customerEntity=new Customer();
		customerEntity.setCustFirstName(customer.custFirstName());
		customerEntity.setCustLastName(customer.custLastName());
		
		Customer savedCustomer=customerService.create(customerEntity);
		
		CustomerDTO custDTO=new CustomerDTO(savedCustomer.getId(),savedCustomer.getCustFirstName(),
				savedCustomer.getCustLastName());
		
		return new ResponseEntity<CustomerDTO>(custDTO,HttpStatus.CREATED);
		
		
	}

}
