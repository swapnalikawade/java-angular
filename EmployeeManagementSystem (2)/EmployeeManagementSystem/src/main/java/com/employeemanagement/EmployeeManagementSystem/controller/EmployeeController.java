//package com.employeemanagement.EmployeeManagementSystem.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatusCode;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.employeemanagement.EmployeeManagementSystem.entities.Employee;
//import com.employeemanagement.EmployeeManagementSystem.service.EmployeeService;
//
//
//@RestController
//@RequestMapping(value="/employee")
//public class EmployeeController {
//	
//	@Autowired
//	EmployeeService employeeService;
//	
//	@GetMapping(value="/{id}")
//	public ResponseEntity<Employee> getEmployee(@PathVariable("id") int id){
//		Employee e = employeeService.getEmployee(id);
//		ResponseEntity<Employee> responseEntity = new ResponseEntity<Employee>(e, HttpStatusCode.valueOf(200));
//		return responseEntity;
//	}
//	
//	@PostMapping
//	public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee){
//		Employee e = employeeService.saveEmployee(employee);
//		ResponseEntity<Employee> responseEntity = new ResponseEntity<Employee>(e, HttpStatusCode.valueOf(200));
//		return responseEntity;
//	}
//	
//	@PutMapping
//	public ResponseEntity<Employee> updateEmployee(@RequestBody Employee employee){
//		Employee e=employeeService.updateEmployee(employee);
//		ResponseEntity<Employee> responseEntity=new  ResponseEntity<Employee>(e,HttpStatusCode.valueOf(200));
//		return responseEntity;
//	}
//	
//	@DeleteMapping
//	public ResponseEntity<Employee> delEmployee(@RequestBody Employee employee){
//		Employee e=employeeService.delEmployee(employee);
//		ResponseEntity<Employee> responseEntity=new  ResponseEntity<Employee>(e,HttpStatusCode.valueOf(200));
//		return responseEntity;
//	}
//}
//
//	
//
