//package com.employeemanagement.EmployeeManagementSystem.serviceImpl;
//
//
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.employeemanagement.EmployeeManagementSystem.entities.Employee;
//import com.employeemanagement.EmployeeManagementSystem.repository.EmployeeRepo;
//import com.employeemanagement.EmployeeManagementSystem.service.EmployeeService;
//
//
//@Service
//public class EmployeeServiceImpl implements EmployeeService {
//	
//	@Autowired
//	EmployeeRepo employeeRepo;
//	
//	@Override
//	public Employee getEmployee(int id) {
//		Optional<Employee> e=employeeRepo.findById(id);
//		if(e.isPresent())
//			return e.get();
//		else
//			return null;
//	}
//	
//
//	@Override
//	public Employee saveEmployee(Employee employee) {
//		Employee e= employeeRepo.save(employee);
//		return e;
//	}
//
//	@Override
//	public Employee updateEmployee(Employee employee) {
//		 Optional<Employee> emp = employeeRepo.findById(employee.getId());
//		    
//		    if (emp.isPresent()) {
//		        Employee employeeFrmDb = emp.get();
//		        employeeFrmDb.setName(employee.getName());
//		        employeeFrmDb.setPost(employee.getPost());
//		        employeeFrmDb.setSalary(employee.getSalary());
//		        
//		        return employeeRepo.save(employeeFrmDb);
//		    } 
//		        return null;  
//	}
//
//	@Override
//	public Employee delEmployee(Employee employee) {
//Optional<Employee> emp = employeeRepo.findById(employee.getId());
//	    
//	    if (emp.isPresent()) {
//	    	Employee employeeFrmDb = emp.get();
//	    	employeeRepo.delete(employeeFrmDb);
//	    	return employeeFrmDb;
//	    } 
//	        return null;
//	}
//
//
//}
