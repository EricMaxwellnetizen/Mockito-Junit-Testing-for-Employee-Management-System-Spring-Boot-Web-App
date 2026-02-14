package com.htc.ems.service;

import java.util.List;

import com.htc.ems.daoimplementation.AllocationDaoImpl;
import com.htc.ems.daoimplementation.EmployeeDaoImpl;
import com.htc.ems.daoimplementation.TrainingDaoImpl;
import com.htc.ems.model.Allocation;
import com.htc.ems.model.Employee;
import com.htc.ems.model.Training;

public interface StreamService{
	 public List<Employee> getEmployeesByTraining(String trainingId);
	  public List<Training> getTrainingBySkillInFeb(String skillId) ;
	  public List<Allocation> getScoreAndStatusByEmployee(String empId);
	  public List<Employee> getEmployeesByTrainingSortedByScore(String trainingId);
	  public List<Training> getTrainingsByTrainer(String trainerId) ;
	  
	}


