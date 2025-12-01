package com.example.SpringRestProjectWithEmployee.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.SpringRestProjectWithEmployee.entity.Customer;

@Repository
public interface CustomerRepository extends CrudRepository<Customer, Long> {

}
