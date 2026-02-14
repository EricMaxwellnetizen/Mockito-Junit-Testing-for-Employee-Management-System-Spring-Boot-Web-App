package com.htc.ems.daoimplementation;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.htc.ems.dao.Employeedao;
import com.htc.ems.dao.Skilldao;
import com.htc.ems.dao.Trainingdao;
import com.htc.ems.exceptions.TrainingNotFoundException;
import com.htc.ems.model.Employee;
import com.htc.ems.model.Skill;
import com.htc.ems.model.Training;
import com.htc.ems.util.DBConstants;
import com.htc.ems.util.DButil;

public class TrainingDaoImpl implements Trainingdao {
    Employeedao empDAO = new EmployeeDaoImpl();
    Skilldao skillDAO = new SkillDaoImpl();

    @Override
    public List<Training> fetchAllTraining() {
        List<Training> trainingList = new ArrayList<>();

        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(DBConstants.GETALLTRAININGSQUERY);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String id = rs.getString("training_id");
                String description = rs.getString("description");
                LocalDate startDate = rs.getDate("start_date").toLocalDate();
                LocalDate endDate = rs.getDate("end_date").toLocalDate();
                Employee requestor = empDAO.fetchEmpById(rs.getString("requestor_id"));
                Employee trainer   = empDAO.fetchEmpById(rs.getString("trainer"));
                Skill skill        = skillDAO.fetchSkillById(rs.getString("skill"));

               
                Training newTraining = new Training(id, description, startDate, endDate, requestor, trainer, skill);
                trainingList.add(newTraining);
                
            }
            return trainingList;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return trainingList;
        
    }

    @Override
    public boolean addTraining(Training training) {
        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(DBConstants.CREATETRAININGQUERY)) {

            ps.setString(1, training.getId());
            ps.setString(2, training.getDescription());
            ps.setDate(3, Date.valueOf(training.getStartdate()));
            ps.setDate(4, Date.valueOf(training.getEnddate()));
            ps.setString(5, training.getRequestor().getId());
            ps.setString(6, training.getTrainer().getId());
            ps.setString(7, training.getSkill().getId());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    @Override
    public boolean removeTraining(String id) throws TrainingNotFoundException {
        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(DBConstants.DELETETRAININGQUERY)) {

            ps.setString(1, id);
            int deleted = ps.executeUpdate();
            return deleted > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    } 
    
    @Override
    public boolean updateTraining(Training training) throws TrainingNotFoundException {
        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(DBConstants.UPDATETRAININGQUERY)) {

            ps.setString(1, training.getDescription());
            ps.setDate(2, Date.valueOf(training.getStartdate()));
            ps.setDate(3, Date.valueOf(training.getEnddate()));
            ps.setString(4, training.getRequestor().getId());
            ps.setString(5, training.getTrainer().getId());
            ps.setString(6, training.getSkill().getId());
            ps.setString(7, training.getId());


            int updated = ps.executeUpdate();
            return updated > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public Training fetchTrainingById(String trainingId) throws TrainingNotFoundException{
        Training newTraining = null;
        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(DBConstants.GET_TRAINING_BY_ID)) {

            ps.setString(1, trainingId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String trainerId = rs.getString("trainer");
                Employee trainer = empDAO.fetchEmpById(trainerId);
                Skill skill = skillDAO.fetchSkillById(rs.getString("skill"));

                String id = rs.getString("training_id");
                String description = rs.getString("description");
                LocalDate startDate = rs.getDate("start_date").toLocalDate();
                LocalDate endDate = rs.getDate("end_date").toLocalDate();
                String reqId = rs.getString("requestor_id");
                String trainerid = rs.getString("trainer");
                String skillId = rs.getString("skill");

                Employee requestor = empDAO.fetchEmpById(rs.getString("requestor_id"));
                Employee trainer1   = empDAO.fetchEmpById(rs.getString("trainer"));
                Skill skill1        = skillDAO.fetchSkillById(rs.getString("skill"));

                return new Training(id, description, startDate, endDate, requestor, trainer1, skill1);

            }
            return newTraining;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return newTraining;
    }
}