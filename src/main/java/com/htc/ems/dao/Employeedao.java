package com.htc.ems.dao;

import java.util.List;

import com.htc.ems.exceptions.EmployeeNotFoundException;
import com.htc.ems.model.Employee;

public interface Employeedao {
	List<Employee> fetchAllEmployee();
	Employee fetchEmpById(String id) throws EmployeeNotFoundException;
	boolean addEmployee(Employee employee);
	boolean removeEmployee(String id) throws EmployeeNotFoundException;
	boolean updateEmployee(Employee employee) throws EmployeeNotFoundException;

}
