package com.htc.ems.service;

import java.sql.SQLException;
import java.util.List;

import com.htc.ems.dto.TrainingInput;
import com.htc.ems.model.Training;

public interface TrainingService {
	
List<Training> getAllTrainings();
boolean createTraining(TrainingInput training) throws SQLException;
public Training getTrainingById(String Id);
boolean removeTraining(String id);
boolean updateTraining(Training training);
}
