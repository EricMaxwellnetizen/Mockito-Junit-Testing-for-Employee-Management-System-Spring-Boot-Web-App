package com.htc.ems.serviceImpl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.htc.ems.dao.Skilldao;
import com.htc.ems.daoimplementation.SkillDaoImpl;
import com.htc.ems.exceptions.EmployeeNotFoundException;
import com.htc.ems.exceptions.SkillNotFoundException;
import com.htc.ems.model.Skill;
import com.htc.ems.service.SkillService;

public class SkillServiceImpl implements SkillService {
    
    private static final Logger log = Logger.getLogger(SkillServiceImpl.class.getName());
    Skilldao skillDao = new SkillDaoImpl();
    
    public SkillServiceImpl(Skilldao skillDao) {
        super();
        this.skillDao = skillDao;
    }

    public SkillServiceImpl() {
        super();
        // TODO Auto-generated constructor stub
    }

    @Override
    public boolean createSkill(Skill skill) throws SQLException {
        // TODO Auto-generated method stub
        return skillDao.addSkill(skill);
    }

    @Override
    public boolean updateSkill(Skill skill) throws SQLException {
        // TODO Auto-generated method stub
        try {
            return skillDao.updateSkill(skill);
        } catch (SkillNotFoundException e) {
            // TODO Auto-generated catch block
            log.info(e.getMessage());
        }
        return false;
    }

    @Override
    public boolean removeSkill(String id) throws SQLException {
        // TODO Auto-generated method stub
        try {
            return skillDao.removeSkill(id);
        } catch (SkillNotFoundException e) {
            // TODO Auto-generated catch block
            log.info(e.getMessage());
        }
        return false;
    }

    @Override
    public List<Skill> getAllSkills() throws SQLException {
        // TODO Auto-generated method stub
        return skillDao.fetchAllSkill();
    }

    @Override
    public Skill getskillById(String skillId) throws SQLException {
    
        try {
            return skillDao.fetchSkillById(skillId);
        } catch (SkillNotFoundException e) {
            // TODO Auto-generated catch block
            log.info(e.getMessage());
        }
        return null;
    }
    
@Override
public boolean addSkillToEmployee(String empId, String skillId) {
    try {
        return skillDao.addSkillToEmployee(empId, skillId);
    } catch (EmployeeNotFoundException e) {
        // TODO Auto-generated catch block
        log.info(e.getMessage());
    }
    return false;
}

@Override
public boolean removeSkillsByEmployeeId(String empId)  {
    try {
        return skillDao.removeSkillsByEmployeeId(empId);
    } catch (EmployeeNotFoundException e) {
        // TODO Auto-generated catch block
        log.info(e.getMessage());
    }
    return false;
    
}

@Override
public boolean loadSkillsFromExcelToDB() {
    return skillDao.loadSkillsFromExcelToDB();
    
}

    

    



}