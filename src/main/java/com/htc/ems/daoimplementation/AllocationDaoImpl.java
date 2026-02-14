package com.htc.ems.daoimplementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import com.htc.ems.dao.Allocationdao;
import com.htc.ems.dao.Employeedao;
import com.htc.ems.dao.Trainingdao;
import com.htc.ems.exceptions.AllocationNotFoundException;
import com.htc.ems.exceptions.EmployeeNotFoundException;
import com.htc.ems.model.Allocation;
import com.htc.ems.model.Employee;
import com.htc.ems.model.Training;
import com.htc.ems.util.DBConstants;
import com.htc.ems.util.DButil;

public class AllocationDaoImpl implements Allocationdao {
    private static final Logger log = Logger.getLogger(AllocationDaoImpl.class.getName());
    Employeedao empDAO = new EmployeeDaoImpl();
    Trainingdao trainingDAO = new TrainingDaoImpl();

    @Override
    public boolean addAllocation(Allocation allocation){
        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(DBConstants.CREATEALLOCATIONQUERY)) {

            ps.setString(1, allocation.getId());
            ps.setString(2, allocation.getTraining().getId());
            ps.setString(3, allocation.getEmployee().getId());
            ps.setString(4, allocation.getStatus());
            ps.setDouble(5, allocation.getScore());
            ps.setString(6, allocation.getRemark());

            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            log.severe("Error adding allocation: " + e.getMessage());
        }
        return false;
    }
    
    

    @Override
    public List<Allocation> getAllAllocations() {
        List<Allocation> list = new ArrayList<>();
        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(DBConstants.GETALLALLOCATIONSQUERY);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Training training = trainingDAO.fetchTrainingById(rs.getString("training"));
                Employee emp = empDAO.fetchEmpById(rs.getString("employee"));

                Allocation allocation = new Allocation(
                        rs.getString("allocation_id"),
                        training,
                        emp,
                        rs.getString("status"),
                        rs.getInt("score"),
                        rs.getString("remark")
                );

                list.add(allocation);
                
            }
            return list;
        } catch (Exception e) {
            log.severe("Error fetching allocations: " + e.getMessage());
        }
		return list;
        
    }

    @Override
    public Allocation getAllocationById(String allocId) throws AllocationNotFoundException {
        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(DBConstants.GET_AllOCATION_BY_ID)) {

            ps.setString(1, allocId);
            ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    Training training = trainingDAO.fetchTrainingById(rs.getString("training"));
                    Employee emp = empDAO.fetchEmpById(rs.getString("employee"));

                    return new Allocation(
                            rs.getString("allocation_id"),
                            training,
                            emp,
                            rs.getString("status"),
                            rs.getInt("score"),
                            rs.getString("remark")
                    );
                
            }

        } catch (Exception e) {
            log.severe("Error fetching allocation by ID: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean updateAllocation(Allocation allocation) throws AllocationNotFoundException {
        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(DBConstants.UPDATEALLOCATIONQUERY)) {

            ps.setString(1, allocation.getTraining().getId());
            ps.setString(2, allocation.getEmployee().getId());
            ps.setString(3, allocation.getStatus());
            ps.setDouble(4, allocation.getScore());
            ps.setString(5, allocation.getRemark());
            ps.setString(6, allocation.getId());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            log.severe("Error updating allocation: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean removeAllocation(String allocId) throws AllocationNotFoundException{
        try (Connection con = DButil.getConnection();
        		PreparedStatement ps =
        			    con.prepareStatement(DBConstants.DELETEALLOCATIONQUERY);
) {

            ps.setString(1, allocId);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            log.severe("Error deleting allocation: " + e.getMessage());
        }
        return false;
    }

	
}