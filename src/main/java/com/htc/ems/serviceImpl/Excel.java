package com.htc.ems.serviceImpl;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.htc.ems.dao.Allocationdao;
import com.htc.ems.daoimplementation.AllocationDaoImpl;
import com.htc.ems.model.Allocation;
import com.htc.ems.model.Skill;

public class Excel {
    
    public static void writeCompletedTrainings(Month month, int year) {

        Allocationdao allocationDAO = new AllocationDaoImpl();
        writeCompletedTrainings(month, year, allocationDAO);
    }

    public static void writeCompletedTrainings(Month month, int year, Allocationdao allocationDAO) {

        try (Workbook wb = new XSSFWorkbook()) {

            Sheet sheet = wb.createSheet("Completed Trainings");

            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Training ID");
            header.createCell(1).setCellValue("Training Description");
            header.createCell(2).setCellValue("Employee ID");
            header.createCell(3).setCellValue("Employee Name");
            header.createCell(4).setCellValue("Score");
            header.createCell(5).setCellValue("Status");
            header.createCell(6).setCellValue("Start Date");
            header.createCell(7).setCellValue("End Date");
            header.createCell(8).setCellValue("Requestor ID");
            header.createCell(9).setCellValue("Requestor Name");
            header.createCell(10).setCellValue("Trainer ID");
            header.createCell(11).setCellValue("Trainer Name");
            header.createCell(12).setCellValue("Skill");

            int rowNum = 1;

            List<Allocation> completedTrainings =
                allocationDAO.getAllAllocations()
                    .stream()
                    .filter(a -> "Completed".equalsIgnoreCase(a.getStatus()))
                    .filter(a ->
                        a.getTraining().getStartdate().getMonth() == month &&
                        a.getTraining().getStartdate().getYear() == year
                    )
                    .collect(Collectors.toList());

            for (Allocation a : completedTrainings) {
                Row row = sheet.createRow(rowNum++);

                row.createCell(0).setCellValue(safeString(a.getTraining().getId()));
                row.createCell(1).setCellValue(safeString(a.getTraining().getDescription()));
                row.createCell(2).setCellValue(safeString(a.getEmployee().getId()));
                row.createCell(3).setCellValue(safeString(a.getEmployee().getName()));
                row.createCell(4).setCellValue(a.getScore());
                row.createCell(5).setCellValue(safeString(a.getStatus()));

                LocalDate sd = a.getTraining().getStartdate();
                LocalDate ed = a.getTraining().getEnddate();
                row.createCell(6).setCellValue(sd != null ? sd.toString() : "");
                row.createCell(7).setCellValue(ed != null ? ed.toString() : "");

                row.createCell(8).setCellValue(safeString(a.getTraining().getRequestor() != null ? a.getTraining().getRequestor().getId() : ""));
                row.createCell(9).setCellValue(safeString(a.getTraining().getRequestor() != null ? a.getTraining().getRequestor().getName() : ""));
                row.createCell(10).setCellValue(safeString(a.getTraining().getTrainer() != null ? a.getTraining().getTrainer().getId() : ""));
                row.createCell(11).setCellValue(safeString(a.getTraining().getTrainer() != null ? a.getTraining().getTrainer().getName() : ""));
                row.createCell(12).setCellValue(safeString(a.getTraining().getSkill() != null ? a.getTraining().getSkill().getDescription() : ""));
            }

            try (FileOutputStream fos = new FileOutputStream("CompletedTrainings.xlsx")) {
                wb.write(fos);
            }

            System.out.println("Excel created successfully");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    
    
    public static void writeCompletedTrainings(List<Skill> ski) {

        try (Workbook wb = new XSSFWorkbook()) {

            Sheet sheet = wb.createSheet("Skill sheet 1");

            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("ID");
            header.createCell(1).setCellValue("Description");

            int rowNum = 1;

            for (Skill a : ski) {
                Row row = sheet.createRow(rowNum++);

                row.createCell(0).setCellValue(safeString(a.getId()));
                row.createCell(1).setCellValue(safeString(a.getDescription()));
            }

            try (FileOutputStream fos = new FileOutputStream("Skills.xlsx")) {
                wb.write(fos);
            }

            System.out.println("Excel created successfully");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    
    private static String safeString(String s) {
        return s == null ? "" : s;
    }
}