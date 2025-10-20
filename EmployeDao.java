package com.codegnan.dao;

import java.util.List;

import com.codegnan.Exceptions.EmployeeNotFoundException;
import com.codegnan.model.Employee;

public interface EmployeDao {
	void save(Employee employee);
	List<Employee> findAll();
	Employee findById(int id) throws EmployeeNotFoundException;
	Employee update(Employee employee) throws EmployeeNotFoundException;
	void deleteByid(int id) throws EmployeeNotFoundException;
	
	
}
