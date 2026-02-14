package com.htc.ems.serviceImpl;

import java.util.List;
import java.util.logging.Logger;

import com.htc.ems.dao.Employeedao;
import com.htc.ems.daoimplementation.EmployeeDaoImpl;
import com.htc.ems.exceptions.EmployeeNotFoundException;
import com.htc.ems.model.Employee;
import com.htc.ems.service.EmployeeService;

public class EmployeeServiceImpl implements EmployeeService{
	
	private static final Logger log = Logger.getLogger(EmployeeServiceImpl.class.getName());	
Employeedao empDao=new EmployeeDaoImpl();

	public EmployeeServiceImpl() {
	super();
}
	public EmployeeServiceImpl(Employeedao empDao) {
		super();
		this.empDao = empDao;
	}
	
	@Override
	public List<Employee> getAllEmployee() {
		if(empDao.fetchAllEmployee().isEmpty())
			return null;
		return empDao.fetchAllEmployee();
	}
	
@Override	
public Employee getEmpById(String empId)
{
	try {
		return empDao.fetchEmpById(empId);
	} catch (EmployeeNotFoundException e) {
		// TODO Auto-generated catch block
		log.info(e.getMessage());
	}
	return null;
}

@Override
public boolean addEmployee(Employee employee) {
	return empDao.addEmployee(employee);
}

@Override
public boolean removeEmployee(String id) {
	try {
		return empDao.removeEmployee(id);
	} catch (EmployeeNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return false;
}

@Override
public boolean updateEmployee(Employee employee) {
	try {
		return empDao.updateEmployee(employee);
	} catch (EmployeeNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return false;
}





}