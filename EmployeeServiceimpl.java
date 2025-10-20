package com.codegnan.service;

import java.util.List;

import com.codegnan.Exceptions.EmployeeNotFoundException;
import com.codegnan.dao.EmployeDao;
import com.codegnan.dao.EmployeeDaoImpl;
import com.codegnan.model.Employee;

public class EmployeeServiceimpl implements EmployeeService{
	EmployeDao employeedao=new EmployeeDaoImpl();
	@Override
	public void addEmployee(Employee employee) {
		employeedao.save(employee);
	}
	@Override
	public List<Employee> getAllEmployees() {
		return employeedao.findAll();
	}

	@Override
	public Employee getEmployeeById(int id) throws EmployeeNotFoundException {
		return employeedao.findById(id);
	}

	@Override
	public Employee updateEmployee(Employee employee) throws EmployeeNotFoundException {
		return employeedao.update(employee);
	}

	@Override
	public void deleteEmployee(int id) throws EmployeeNotFoundException {
		employeedao.deleteByid(id);
		
	}

}
