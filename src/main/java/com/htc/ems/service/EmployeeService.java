package com.htc.ems.service;

import java.util.List;

import com.htc.ems.model.Employee;

public interface EmployeeService {
	List<Employee> getAllEmployee();
	 Employee getEmpById(String empId);
	 boolean addEmployee(Employee employee);
	 boolean removeEmployee(String id);
	 boolean updateEmployee(Employee employee);

}
