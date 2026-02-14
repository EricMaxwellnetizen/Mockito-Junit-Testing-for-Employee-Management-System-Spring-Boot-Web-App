package com.htc.ems.daoimplementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import com.htc.ems.exceptions.EmployeeNotFoundException;
import com.htc.ems.model.Skill;
import com.htc.ems.util.DBConstants;
import com.htc.ems.util.DButil;

public class EmpSkillsDao {

    private static final Logger log = Logger.getLogger(EmpSkillsDao.class.getName());
    
    public List<Skill> fetchSkillsByEmployeeId(String empId) throws EmployeeNotFoundException{
        List<Skill> skills = new ArrayList<>();
        try (Connection con = DButil.getConnection();
             PreparedStatement ps = con.prepareStatement(DBConstants.Get_Skills_from_SkillTable_by_empId)) {

            ps.setString(1, empId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Skill skill = new Skill(
                        rs.getString("skill_id"),
                        rs.getString("description")
                    );
                    skills.add(skill);
                }
            }
        } catch (Exception e) {
            log.info(e.getMessage());
        }
        return skills;
    }

}