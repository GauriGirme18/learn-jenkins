package com.example.SpringRestProjectWithEmployee.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringRestProjectWithEmployee.entity.Customer;
import com.example.SpringRestProjectWithEmployee.repository.CustomerRepository;

@Service
public class CustomerService {
	
	@Autowired
	private CustomerRepository customerRepository;
	
	public Customer create(Customer customer) {
		return customerRepository.save(customer);
	}

}
