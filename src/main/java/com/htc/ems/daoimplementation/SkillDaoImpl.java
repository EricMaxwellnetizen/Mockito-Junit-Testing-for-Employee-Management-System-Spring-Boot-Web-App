package com.htc.ems.daoimplementation;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.htc.ems.dao.Skilldao;
import com.htc.ems.exceptions.EmployeeNotFoundException;
import com.htc.ems.exceptions.SkillNotFoundException;
import com.htc.ems.model.Employee;
import com.htc.ems.model.Skill;
import com.htc.ems.util.DBConstants;
import com.htc.ems.util.DButil;


public class SkillDaoImpl implements Skilldao{
      private static final Logger log = Logger.getLogger(SkillDaoImpl.class.getName());
      
      public List<Skill> fetchAllSkill() {
         List<Skill> skills = new ArrayList();
            Connection con = null;
            PreparedStatement ps = null;
            ResultSet rs = null;
            try {
                con = DButil.getConnection();
                ps = con.prepareStatement(DBConstants.GETALLSKILLSQUERY);
                rs = ps.executeQuery();

                while (rs.next()) {
                    Skill skill=new Skill(
                        
                        rs.getString("skill_id"),
                        rs.getString("description")
                       
                    );
                    skills.add(skill);
                    log.info("Skill id: " + skill.getId() +
                             ", Description: " + skill.getDescription() );
                }

            } catch (Exception e) {
                log.info("Error fetching all users: " + e.getMessage());
            } finally {
                try { if (rs != null) rs.close(); } catch (Exception e) {log.info(e.getMessage());}
                try { if (ps != null) ps.close(); } catch (Exception e) {log.info(e.getMessage());}
                try { if (con != null) con.close(); } catch (Exception e) {log.info(e.getMessage());}
            }

            return skills;
        }
            


    public Skill fetchSkillById(String id) throws SkillNotFoundException {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Skill skill = null;
       
        try {
            con = DButil.getConnection();
            ps = con.prepareStatement(DBConstants.GET_SKILL_BYID);
            ps.setString(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
               skill=new Skill(
                        rs.getString("skill_id"),
                        rs.getString("description")
                );
               
                
            }

        } catch (Exception e) {
            log.info("Error fetching skill by ID: " + e.getMessage());
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {log.info(e.getMessage());}
            try { if (ps != null) ps.close(); } catch (Exception e) {log.info(e.getMessage());}
            try { if (con != null) con.close(); } catch (Exception e) {log.info(e.getMessage());}
        }
        return skill;
        }
    

    
    public boolean addSkill(Skill skill) {
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DButil.getConnection();
            ps = con.prepareStatement(DBConstants.CREATESKILLPQUERY);

            ps.setString(1, skill.getId());
            ps.setString(2, skill.getDescription());
            

            int rows = ps.executeUpdate();
            if (rows > 0) {
                log.info("Skill added: " + skill.getId());
                return true;
            } else {
                log.info("Failed to add skill: " + skill.getDescription());
            }

        } catch (Exception e) {
            log.info("Error adding skill: " + e.getMessage());
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {log.info(e.getMessage());}
            try { if (con != null) con.close(); } catch (Exception e) {log.info(e.getMessage());}
        }
        return false;
    
    }

    public boolean removeSkill(String id) throws SkillNotFoundException {
        
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DButil.getConnection();
            ps = con.prepareStatement(DBConstants.DELETESKILLQUERY);

            ps.setString(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                log.info("Skill deleted " + id);
                return true;
            } else {
                log.info("Failed to delete skill with ID: " + id);
            }

        } catch (Exception e) {
            log.info("Error deleting skill: " + e.getMessage());
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {log.info(e.getMessage());}
            try { if (con != null) con.close(); } catch (Exception e) {log.info(e.getMessage());}
        }
        return false;
    }
    

    public boolean updateSkill(Skill skill) throws SkillNotFoundException {
         Connection con = null;
            PreparedStatement ps = null;
            try {
                con = DButil.getConnection();
                ps = con.prepareStatement(DBConstants.UPDATESKILLQUERY);

                // Updated parameter order: description then id (matches SQL)
                ps.setString(1, skill.getDescription());
                ps.setString(2, skill.getId());
                

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    log.info("skil  updated: " + skill.getId());
                    return true;
                } else {
                    log.info("Failed to updateskill: " + skill.getDescription());
                }

            } catch (Exception e) {
                log.info("Error updating skill  " + e.getMessage());
            } finally {
                try { if (ps != null) ps.close(); } catch (Exception e) {log.info(e.getMessage());}
                try { if (con != null) con.close(); } catch (Exception e) {log.info(e.getMessage());}
            }
            return false;
            
        }

    @Override
    public boolean addSkillToEmployee(String empId, String skillId)  throws EmployeeNotFoundException{
        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "INSERT INTO emp_skill(skill_id, emp_id) VALUES (?, ?)") ) {
            ps.setString(1, skillId);
            ps.setString(2, empId);
            if(ps.executeUpdate() >0) {
                return true;
            }

        } catch (Exception e) {
            log.info(e.getMessage());
        }
    return false;
    }

    @Override
    public boolean removeSkillsByEmployeeId(String empId)  throws EmployeeNotFoundException {
        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "DELETE FROM emp_skill WHERE emp_id = ?") ) {
            ps.setString(1, empId);
            if(ps.executeUpdate() >0) return true;
        } catch (Exception e) {
            log.info(e.getMessage());
        }
    return false;
    }

    public boolean loadSkillsFromExcelToDB() {

        // Use try-with-resources for DB and workbook
        try (Connection con = DButil.getConnection();
             PreparedStatement pst = con.prepareStatement(DBConstants.CREATESKILLPQUERY);
             FileInputStream fis = new FileInputStream("Skills.xlsx");
             Workbook workbook = new XSSFWorkbook(fis))
        {
            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);
                if (row == null) continue;

                String id = getCellValue(row.getCell(0));
                String description = getCellValue(row.getCell(1));

                // Skip if row is empty
                if (id.isEmpty() && description.isEmpty()) continue;

                pst.setString(1, id);
                pst.setString(2, description);
                pst.addBatch();
            }

            int[] results = pst.executeBatch();
            for (int r : results) {
                if (r == 0) {
                    // one of the inserts failed
                    return false;
                }
            }

            log.info("Skill data successfully loaded from Excel to DB");
            return true;

        } catch (Exception e) {
            log.info(e.getMessage());
        }
        
        return false;
    }

    // Helper method to avoid NullPointerException
    private String getCellValue(Cell cell) {
        if (cell == null) return "";

        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue().trim();
            case NUMERIC: return String.valueOf((long)cell.getNumericCellValue());
            case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                try {
                    return cell.getStringCellValue().trim();
                } catch (Exception ex) {
                    return "";
                }
            default: return "";
        }
    }

}