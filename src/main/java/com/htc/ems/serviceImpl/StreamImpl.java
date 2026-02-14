package com.htc.ems.serviceImpl;

import java.time.Month;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.htc.ems.daoimplementation.AllocationDaoImpl;
import com.htc.ems.daoimplementation.EmployeeDaoImpl;
import com.htc.ems.daoimplementation.TrainingDaoImpl;
import com.htc.ems.model.Allocation;
import com.htc.ems.model.Employee;
import com.htc.ems.model.Training;
import com.htc.ems.service.AllocationService;
import com.htc.ems.service.EmployeeService;
import com.htc.ems.service.StreamService;
import com.htc.ems.service.TrainingService;

public class StreamImpl implements StreamService {
 EmployeeService employee = new EmployeeServiceImpl();
     TrainingService training = new TrainingServiceImpl();
    AllocationService allocation = new AllocationServiceImpl();

	// I. Get all employees by training ID
    
   /*public List<Employee> getEmployeesByTraining(String trainingId) {
        return allocationDAO.getAllAllocations()
                .stream()
              .filter(a -> a.getTraining().equals(trainingId))
                .map(Allocation::getEmployee)
                .distinct()
                .collect(Collectors.toList());
    }*/

    public StreamImpl(EmployeeService employee, TrainingService training, AllocationService allocation) {
		super();
		this.employee = employee;
		this.training = training;
		this.allocation = allocation;
	}

	public StreamImpl() {
		super();
	}

	// II. Find training details for given skill in February 2023
    @Override
    public List<Training> getTrainingBySkillInFeb(String skillId) {
       /* return training.getAllTrainings()
                .stream()
                .filter(t -> t.getSkill().getId().equals(skillId))
                .filter(t -> t.getStartdate().getMonth() == Month.FEBRUARY && t.getStartdate().getYear() == 2023)
                .collect(Collectors.toList());*/
    	return training.getAllTrainings().stream()
    			.filter(t->t.getSkill().getId().equalsIgnoreCase(skillId)).
    			filter(t->t.getStartdate().getMonth()==Month.FEBRUARY && t.getStartdate().getYear()==2023)
    			.collect(Collectors.toList());
    }

    // III. Get all score and status of given employee
   
    	
    	/*return allocation.getAllAllocations()
                .stream()
                .filter(a -> a.getEmployee().getId().equals(empId))
                .collect(Collectors.toList());
    }*/
    	@Override
    	public List<Allocation> getScoreAndStatusByEmployee(String empId) {
    		System.out.println(allocation.getAllAllocations());
    	    return allocation.getAllAllocations()
    	            .stream()
    	            .filter(a -> a.getEmployee() != null 
    	                      && a.getEmployee().getId() != null 
    	                      && a.getEmployee().getId().trim().equalsIgnoreCase(empId.trim()))
    	            .collect(Collectors.toList());
    	}
    
    // IV. Get employees by training ID, sorted by score
    @Override
    public List<Employee> getEmployeesByTrainingSortedByScore(String trainingId) {
        return allocation.getAllAllocations()
                .stream()
                .filter(a -> a.getTraining().getId().equalsIgnoreCase(trainingId))
                .sorted(Comparator.comparingDouble(Allocation::getScore).reversed()) // descending order
                .map(Allocation::getEmployee)
                .collect(Collectors.toList());
    }

    // V. Display trainings taken by given trainer
    @Override
    public List<Training> getTrainingsByTrainer(String trainerId) {
        return training.getAllTrainings()
                .stream()
                .filter(t -> t.getTrainer().getId().equalsIgnoreCase(trainerId))
                .collect(Collectors.toList());
    }

	@Override
	public List<Employee> getEmployeesByTraining(String trainingId) {
		return allocation.getAllAllocations()
                .stream()
              .filter(a -> a.getTraining().getId().equalsIgnoreCase(trainingId))
                .map(Allocation::getEmployee)
                .distinct()
                .collect(Collectors.toList());
	}
}