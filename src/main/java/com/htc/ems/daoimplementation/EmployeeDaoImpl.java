package com.htc.ems.daoimplementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import com.htc.ems.dao.Employeedao;
import com.htc.ems.dao.Skilldao;
import com.htc.ems.exceptions.EmployeeNotFoundException;
import com.htc.ems.model.Employee;
import com.htc.ems.model.Skill;
import com.htc.ems.util.DBConstants;
import com.htc.ems.util.DButil;




public class EmployeeDaoImpl implements Employeedao {
    Skilldao skillDao=new SkillDaoImpl() ;
    EmpSkillsDao empskill = new EmpSkillsDao();

      private static final Logger log = Logger.getLogger(SkillDaoImpl.class.getName());
      
      @Override
    public List<Employee> fetchAllEmployee() {
    
            List<Employee> employees = new ArrayList<Employee>();
            try (Connection con = DButil.getConnection();
                 PreparedStatement ps = con.prepareStatement(DBConstants.GETALLEMPSQUERY);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {    
               
                    Employee employee=new Employee(
                        rs.getString("emp_id"),
                        rs.getString("emp_name"),
                        rs.getDate("emp_doj").toLocalDate(),
                        rs.getString("emp_designation"),
                        rs.getString("emp_department")
                    );
                    List<Skill> skills = empskill.fetchSkillsByEmployeeId(employee.getId());
                   employee.setSkills(skills);

                    employees.add(employee);
                  
                  
                }

            } catch (Exception e) {
                log.info("Error fetching all Employees: " + e.getMessage());
            }

            return employees;
        
    }
      
      @Override
    public Employee fetchEmpById(String id) throws EmployeeNotFoundException{
        
        Employee employee=null;
        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(DBConstants.GET_EMP_ID)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    employee=new Employee(
                            rs.getString("emp_id"),
                            rs.getString("emp_name"),
                            rs.getDate("emp_doj").toLocalDate(),
                            rs.getString("emp_designation"),
                            rs.getString("emp_department")
                    );
                    List<Skill> skills = empskill.fetchSkillsByEmployeeId(employee.getId());
                    employee.setSkills(skills);
                }
            }
        } catch (Exception e) {
            log.info("Error fetching employee by ID: " + e.getMessage());
        }
        return employee;
        
    }
      @Override
    public boolean addEmployee(Employee employee) {
        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(DBConstants.CREATEEMPQUERY)) {

            ps.setString(1, employee.getId());
            ps.setString(2, employee.getName());
            ps.setDate(3, java.sql.Date.valueOf(employee.getDoj()));
            ps.setString(4, employee.getDesignation());
            ps.setString(5, employee.getDepartment());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                log.info("Employee added: " + employee.getName());

                if (employee.getSkills() != null) {
                    for (Skill skill : employee.getSkills()) {
                        skillDao.addSkillToEmployee(employee.getId(), skill.getId());
                    }
                }
                return true;
            }

        } catch (Exception e) {
            log.info("Error adding employee: " + e.getMessage());
        }

        return false;
    }

      @Override
    public boolean removeEmployee(String id) throws EmployeeNotFoundException{
        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(DBConstants.DELETEQUERY)) {
            ps.setString(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            log.info(e.getMessage());
        }
        return false;
    }
    
      @Override
    public boolean updateEmployee(Employee employee) throws EmployeeNotFoundException{
        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(DBConstants.UPDATEEMPQUERY)) {

            ps.setString(1, employee.getName());
            ps.setDate(2, java.sql.Date.valueOf(employee.getDoj()));
            ps.setString(3,employee.getDesignation());
            ps.setString(4,employee.getDepartment());
            ps.setString(5, employee.getId());
            

            int rows = ps.executeUpdate();
            if (rows > 0) {
                log.info("Employee updated: " + employee.getName());
                // only update skills if main update succeeded
                skillDao.removeSkillsByEmployeeId(employee.getId());
                if (employee.getSkills() != null) {
                    for (Skill skill : employee.getSkills()) {
                        skillDao.addSkillToEmployee(employee.getId(), skill.getId());
                    }
                }
                return true;
            } else {
                log.info("Failed to update employee: " + employee.getName());
            }

        } catch (Exception e) {
            log.info("Error updating employee " + e.getMessage());
        }
        return false;
    }    
}