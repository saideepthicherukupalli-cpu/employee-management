package com.practice.employee_management.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	@GetMapping("api/employees")
	public String getEmployees() {

		return "Employee API is working from MAin and feature";

	}

}
