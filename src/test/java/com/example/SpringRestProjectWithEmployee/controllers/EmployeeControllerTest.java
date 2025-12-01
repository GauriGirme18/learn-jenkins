package com.example.SpringRestProjectWithEmployee.controllers;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;

import com.example.SpringRestProjectWithEmployee.dto.EmployeeDtoResponse;
import com.example.SpringRestProjectWithEmployee.entity.Employee.Department;
import com.example.SpringRestProjectWithEmployee.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;

//gives access to everything in src main folder limits the scope to one or given controllers ...
//by passing controllers=EmployeeController.class
//spring only registers that controller(and MVC bits it needs).This makes tests fast and focused.

@WebMvcTest(controllers=EmployeeController.class)    //SpringJpaTest
//DataJpaTest=>for repository
public class EmployeeControllerTest 
{
	@Autowired
	MockMvc mvc;  //MockMvc=>perform HTTP calls without starting a server
	
	@MockBean
	EmployeeService service;  //mocked bean injected into controller
	
	@Autowired
	ObjectMapper om;  //auto-configured Jackson mapper for JSON(from-starter-test

	@Test
	@DisplayName("GET /api/employee/{id} -> 200 with DTO JSON when found")
	void getById_ok() throws Exception{
		EmployeeDtoResponse dto=new 
				EmployeeDtoResponse(10L,"Asha","Verma","asha@acme.com","9999999999",
						30,LocalDate.now(),Department.IT);
		
		when(service.getEmployee(10L)).thenReturn(dto);
		mvc.perform(get("/api/employee/{id}",10)).andExpect(status().isOk())
		.andExpect((ResultMatcher) content().contentType(MediaType.APPLICATION_JSON))
		.andExpect(jsonPath("$.id").value(10))
		.andExpect(jsonPath("$.firstName").value("Asha"));
	}

}
