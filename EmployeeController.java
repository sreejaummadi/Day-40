package com.codegnan.controller;

import java.util.List;

import com.codegnan.Exceptions.EmployeeNotFoundException;
import com.codegnan.model.Employee;
import com.codegnan.service.EmployeeService;
import com.codegnan.service.EmployeeServiceimpl;

public class EmployeeController {

	public static void main(String[] args) {
		EmployeeService service=new EmployeeServiceimpl();
		service.addEmployee(new Employee(101,"sreeja",70000));
		service.addEmployee(new Employee(102,"siri",80000));
		service.addEmployee(new Employee(103,"Chikky",90000));
		service.addEmployee(new Employee(104,"Ummadi",50000));
		service.addEmployee(new Employee(105,"Chandana",60000));
		System.out.println("Employee Object created Successfully");
		System.out.println("Display All Employee");
		List<Employee>employees=service.getAllEmployees();
		for(Employee emp:employees) {
			System.out.println(emp);
		} 
		System.out.println("Display the employee with id 103");
		try {
			Employee foundEmployee=service.getEmployeeById(103);
			System.out.println(foundEmployee);
		} catch (EmployeeNotFoundException e) {
			e.printStackTrace();
		}
		System.out.println("Update the employee with id 102");
		try {
			Employee updatedEmployee=service.updateEmployee(new Employee(102,"Sunny",700000));
			System.out.println(updatedEmployee);
		} catch (EmployeeNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		System.out.println("delete Employee with id 101");
		try {
			service.deleteEmployee(101);
			System.out.println("Employee Deleted Successfully");
		} catch (EmployeeNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("After all Operation Employees are ");
		List<Employee>employee=service.getAllEmployees();
		for(Employee emp:employee) {
			System.out.println(emp);
		} 
		
	}

}
