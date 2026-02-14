package com.htc.ems.dao;

import java.util.List;
import java.util.Optional;

import com.htc.ems.exceptions.TrainingNotFoundException;
import com.htc.ems.model.Training;

public interface Trainingdao {
	List<Training> fetchAllTraining();
 Training fetchTrainingById(String trainingId) throws TrainingNotFoundException;
	boolean addTraining(Training training);
	boolean removeTraining(String id) throws TrainingNotFoundException;
	boolean updateTraining (Training training) throws TrainingNotFoundException;

}
