package com.htc.ems.serviceImpl;

import java.util.List;
import java.util.logging.Logger;

import com.htc.ems.dao.Allocationdao;
import com.htc.ems.daoimplementation.AllocationDaoImpl;
import com.htc.ems.dto.AllocationInput;
import com.htc.ems.dto.TrainingInput;
import com.htc.ems.exceptions.AllocationNotFoundException;
import com.htc.ems.model.Allocation;
import com.htc.ems.model.Employee;
import com.htc.ems.model.Skill;
import com.htc.ems.model.Training;
import com.htc.ems.service.AllocationService;
import com.htc.ems.service.EmployeeService;
import com.htc.ems.service.SkillService;
import com.htc.ems.service.TrainingService;

public class AllocationServiceImpl implements AllocationService {
	
	private static final Logger log = Logger.getLogger(AllocationServiceImpl.class.getName());
Allocationdao dao=new AllocationDaoImpl();
	EmployeeService empService=new EmployeeServiceImpl();
	SkillService skillService=new SkillServiceImpl();
	TrainingService trainingService=new TrainingServiceImpl();
	
	public AllocationServiceImpl() {
	super();
}

	public AllocationServiceImpl(Allocationdao dao) {
	super();
	this.dao = dao;
}
	
	@Override
	public boolean createAllocation(AllocationInput allocation) {
		// TODO Auto-generated method stub
		Training training=trainingService.getTrainingById(allocation.getTrainingId());
		Employee employee=empService.getEmpById(allocation.getEmployeeId());
		
		Allocation newAllocation = new Allocation();
		newAllocation.setId(allocation.getId());
		newAllocation.setTraining(training);
		newAllocation.setEmployee(employee);
		newAllocation.setScore(allocation.getScore());
		newAllocation.setRemark(allocation.getRemark());
		newAllocation.setStatus(allocation.getStatus());
		
		return dao.addAllocation(newAllocation);
	}
	@Override
	public List<Allocation> getAllAllocations() {
			return dao.getAllAllocations();
	}
	
	@Override
	public Allocation getAllocationById(String allocId) {
		try {
			return dao.getAllocationById(allocId);
		} catch (AllocationNotFoundException e) {
			// TODO Auto-generated catch block
			log.info(e.getMessage());
		}
		return null;
	}
	
	@Override
	public boolean updateAllocation(Allocation allocation) {
		try {
			return dao.updateAllocation(allocation);
		} catch (AllocationNotFoundException e) {
			// TODO Auto-generated catch block
			log.info(e.getMessage());
		}
		return false;
	}
	
	@Override
	public boolean removeAllocation(String allocId) {
		try {
			return dao.removeAllocation(allocId);
		} catch (AllocationNotFoundException e) {
			// TODO Auto-generated catch block
			log.info(e.getMessage());
		}
		return false;
	}

}
