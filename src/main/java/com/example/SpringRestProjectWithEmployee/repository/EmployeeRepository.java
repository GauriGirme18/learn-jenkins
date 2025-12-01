package com.example.SpringRestProjectWithEmployee.repository;
 
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.SpringRestProjectWithEmployee.entity.Employee;
 
@Repository
public interface EmployeeRepository extends CrudRepository<Employee, Long> {

     //These are Spring Data JPA derived query methods

	//JPA will create queries for us and we will see queries running in log files

	public boolean existsByEmailIgnoreCase(String email);

	public boolean existsByPhoneNumber(String phoneNumber);

}

 