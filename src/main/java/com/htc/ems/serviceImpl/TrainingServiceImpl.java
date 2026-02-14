package com.htc.ems.serviceImpl;

import java.sql.SQLException;
import java.util.List;
import java.util.logging.Logger;

import com.htc.ems.dao.Trainingdao;
import com.htc.ems.daoimplementation.TrainingDaoImpl;
import com.htc.ems.dto.TrainingInput;
import com.htc.ems.exceptions.TrainingNotFoundException;
import com.htc.ems.model.Employee;
import com.htc.ems.model.Skill;
import com.htc.ems.model.Training;
import com.htc.ems.service.EmployeeService;
import com.htc.ems.service.SkillService;
import com.htc.ems.service.TrainingService;


public class TrainingServiceImpl implements TrainingService {
	
	private static final Logger log = Logger.getLogger(TrainingServiceImpl.class.getName());
	Trainingdao dao=new TrainingDaoImpl();
	EmployeeService employeeService=new EmployeeServiceImpl();
	SkillService skillService=new SkillServiceImpl();
	Training newTraining;
	
	public TrainingServiceImpl(Trainingdao dao) {
	super();
	this.dao = dao;
}
    // New constructor for dependency injection (used in tests)
    public TrainingServiceImpl(Trainingdao dao, EmployeeService employeeService, SkillService skillService) {
        super();
        this.dao = dao;
        this.employeeService = employeeService;
        this.skillService = skillService;
    }
	public TrainingServiceImpl() {
		super();
	}
	@Override
	public boolean createTraining(TrainingInput training) {
		 // Resolve related entities first
		 Employee trainer = employeeService.getEmpById(training.getTrainerId());
		 Skill skill = null;
		 try {
			 skill = skillService.getskillById(training.getSkillId());
		 } catch (SQLException e) {
			 log.info("Error fetching skill: " + e.getMessage());
			 return false;
		 }
		 Employee requestor = employeeService.getEmpById(training.getRequestorId());

		 newTraining = new Training();
		 newTraining.setId(training.getId());
		 newTraining.setDescription(training.getDescription());
		 newTraining.setStartdate(training.getStartDate());
		 newTraining.setEnddate(training.getEndDate());
		 newTraining.setTrainer(trainer);
		 newTraining.setRequestor(requestor);
		 newTraining.setSkill(skill);

		 // Delegate to DAO; catch any exception and return false on failure
		 try {
			 return dao.addTraining(newTraining);
		 } catch (Exception e) {
			 log.info("Error adding training: " + e.getMessage());
			 return false;
		 }
	}

	
	@Override
	public List<Training> getAllTrainings() {
			return dao.fetchAllTraining();
	}
	
	@Override
	public Training getTrainingById(String Id)
	{
		try {
			return(dao.fetchTrainingById(Id));
		} catch (TrainingNotFoundException e) {
			// TODO Auto-generated catch block
			log.info(e.getMessage());log.info(e.getMessage());
		}
		return null;
	}
	@Override
    public boolean removeTraining(String id) {
    	try {
			return dao.removeTraining(id);
		} catch (TrainingNotFoundException e) {
			// TODO Auto-generated catch block
			log.info(e.getMessage());
		}
		return false;
    }
	@Override
    public boolean updateTraining(Training training) {
		try {
			return dao.updateTraining(training);
		} catch (TrainingNotFoundException e) {
			// TODO Auto-generated catch block
			log.info(e.getMessage());
		}
		return false;
    	
    }
	
}