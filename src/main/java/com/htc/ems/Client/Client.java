package com.htc.ems.Client;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Month;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.htc.ems.dto.AllocationInput;
import com.htc.ems.dto.TrainingInput;
import com.htc.ems.model.Allocation;
import com.htc.ems.model.Employee;
import com.htc.ems.model.Skill;
import com.htc.ems.model.Training;
import com.htc.ems.service.AllocationService;
import com.htc.ems.service.EmployeeService;
import com.htc.ems.service.SkillService;
import com.htc.ems.service.TrainingService;
import com.htc.ems.serviceImpl.*;

public class Client {

    public static void main(String[] args) {
    	
    	System.out.println("hi");
        EmployeeService employeeService = new EmployeeServiceImpl();
        SkillService skillService = new SkillServiceImpl();
        TrainingService trainingService = new TrainingServiceImpl();
        AllocationService allocationService = new AllocationServiceImpl();

        
        // ---------- Skills ----------
        Skill javaSkill = new Skill("SK01", "Java Programming");
        Skill sqlSkill = new Skill("SK02", "SQL & Database");

        List<Skill> emp1Skills = Arrays.asList(javaSkill, sqlSkill);
        List<Skill> emp2Skills = Arrays.asList(javaSkill);
//
        // ---------- Employees ----------
        Employee emp1 = new Employee(
                "E001",
                "Arun",
                LocalDate.of(2021, 3, 15),
                "Software Engineer",
                "IT"
                
        );

        Employee emp2 = new Employee(
                "E002",
                "Divya",
                LocalDate.of(2020, 7, 10),
                "Senior Engineer",
                "IT"
        );

        Employee emp3 = new Employee(
                "E003",
                "Karthik",
                LocalDate.of(2019, 1, 5),
                "Tech Lead",
                "IT"
        );
        
        employeeService.addEmployee(emp3);
        employeeService.addEmployee(emp1);
        employeeService.addEmployee(emp2);
//
//        // ---------- Training ----------
//        Training training1 = new Training(
//                "T001",
//                "Advanced Java Training",
//                LocalDate.of(2024, 1, 10),
//                LocalDate.of(2024, 1, 20),
//                emp3,          // requestor
//                emp2,          // trainer
//                javaSkill
//        );
//
//        Training training2 = new Training(
//                "T002",
//                "SQL Bootcamp",
//                LocalDate.of(2024, 2, 5),
//                LocalDate.of(2024, 2, 12),
//                emp1,
//                emp3,
//                sqlSkill
//        );
//
//        // ---------- Allocation ----------
//        Allocation allocation1 = new Allocation(
//                "A001",
//                training1,
//                emp1,
//                "ALLOCATED",
//                85,
//                "Completed successfully"
//        );
//
//        Allocation allocation2 = new Allocation(
//                "A002",
//                training2,
//                emp2,
//                "IN_PROGRESS",
//                0,
//                "Ongoing training"
//        );
//
//        // ---------- Print Objects ----------
//        System.out.println(javaSkill);
//        System.out.println(emp1);
//        System.out.println(training1);
//        System.out.println(allocation1);
//        
//        
//        
//        
//        
//        
//     // ---------- TrainingInput DTO ----------
//        TrainingInput trainingInput1 = new TrainingInput(
//                "T101",
//                "Spring Boot Training",
//                LocalDate.of(2024, 3, 1),
//                LocalDate.of(2024, 3, 10),
//                "E003",    // requestorId
//                "E002",    // trainerId
//                "SK01"     // skillId
//        );
//
//        TrainingInput trainingInput2 = new TrainingInput();
//        trainingInput2.setId("T102");
//        trainingInput2.setDescription("Microservices Training");
//        trainingInput2.setStartDate(LocalDate.of(2024, 4, 5));
//        trainingInput2.setEndDate(LocalDate.of(2024, 4, 15));
//        trainingInput2.setRequestorId("E001");
//        trainingInput2.setTrainerId("E003");
//        trainingInput2.setSkillId("SK02");
//
//        // ---------- AllocationInput DTO ----------
//        AllocationInput allocationInput1 = new AllocationInput(
//                "A101",
//                "T101",
//                "E001",
//                "ALLOCATED",
//                0,
//                "Assigned for training"
//        );
//
//        AllocationInput allocationInput2 = new AllocationInput();
//        allocationInput2.setId("A102");
//        allocationInput2.setTrainingId("T102");
//        allocationInput2.setEmployeeId("E002");
//        allocationInput2.setStatus("COMPLETED");
//        allocationInput2.setScore(90);
//        allocationInput2.setRemark("Excellent performance");
//
//        // ---------- Print DTOs ----------
//        System.out.println(trainingInput1);
//        System.out.println(allocationInput1);
//    
        
        /* ---------------------------------------------------
           1. LOAD SKILLS FROM EXCEL INTO DB
        --------------------------------------------------- */
        skillService.loadSkillsFromExcelToDB();

        /* ---------------------------------------------------
           2. CREATE TRAINING
        --------------------------------------------------- */
        TrainingInput trainingInput = new TrainingInput(
                "TR101",
                "Java Advanced Training",
                LocalDate.of(2023, Month.FEBRUARY, 5),
                LocalDate.of(2023, Month.FEBRUARY, 15),
                "E001",     // requestor
                "E002",     // trainer
                "SK001"       // skill
        );

        try {
			trainingService.createTraining(trainingInput);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        /* ---------------------------------------------------
           3. CREATE ALLOCATION
        --------------------------------------------------- */
        AllocationInput allocationInput = new AllocationInput(
                "AL001",
                "TR101",
                "E003",
                "Completed",
                85,
                "Good performance"
        );

        allocationService.createAllocation(allocationInput);

        /* ---------------------------------------------------
           4. GET ALL EMPLOYEES BY TRAINING (Stream API)
        --------------------------------------------------- */
        String trainingId = "TR101";

        List<Employee> employeesByTraining =
                allocationService.getAllAllocations().stream()
                        .filter(a -> a.getTraining().getId().equals(trainingId))
                        .map(Allocation::getEmployee)
                        .distinct()
                        .collect(Collectors.toList());

        System.out.println("\nEmployees for Training " + trainingId);
        employeesByTraining.forEach(System.out::println);

        /* ---------------------------------------------------
           5. FIND TRAINING FOR GIVEN SKILL IN FEB 2023
        --------------------------------------------------- */
        String skillId = "SK001";

        List<Training> febTrainings =
                trainingService.getAllTrainings().stream()
                        .filter(t -> t.getSkill().getId().equals(skillId))
                        .filter(t -> t.getStartdate().getMonth() == Month.FEBRUARY
                                && t.getStartdate().getYear() == 2023)
                        .collect(Collectors.toList());

        System.out.println("\nTrainings for Skill " + skillId + " in Feb 2023");
        febTrainings.forEach(System.out::println);

        /* ---------------------------------------------------
           6. FIND ALL SCORES & STATUS FOR GIVEN EMPLOYEE
        --------------------------------------------------- */
        String empId = "E003";

        allocationService.getAllAllocations().stream()
                .filter(a -> a.getEmployee().getId().equals(empId))
                .forEach(a ->
                        System.out.println(
                                "Training: " + a.getTraining().getId() +
                                " | Score: " + a.getScore() +
                                " | Status: " + a.getStatus()
                        )
                );

        /* ---------------------------------------------------
           7. DISPLAY EMPLOYEES BY TRAINING SORTED BY SCORE
        --------------------------------------------------- */
        System.out.println("\nEmployees sorted by score for training " + trainingId);

        allocationService.getAllAllocations().stream()
                .filter(a -> a.getTraining().getId().equals(trainingId))
                .sorted(Comparator.comparingInt(Allocation::getScore).reversed())
                .forEach(a ->
                        System.out.println(
                                a.getEmployee().getName() +
                                " -> Score: " + a.getScore()
                        )
                );

        /* ---------------------------------------------------
           8. DISPLAY TRAININGS TAKEN BY A TRAINER
        --------------------------------------------------- */
        String trainerId = "E002";

        List<Training> trainingsByTrainer =
                trainingService.getAllTrainings().stream()
                        .filter(t -> t.getTrainer().getId().equals(trainerId))
                        .collect(Collectors.toList());

        System.out.println("\nTrainings handled by trainer " + trainerId);
        trainingsByTrainer.forEach(System.out::println);

        /* ---------------------------------------------------
           9. WRITE COMPLETED TRAININGS TO EXCEL
        --------------------------------------------------- */
        Excel.writeCompletedTrainings(Month.FEBRUARY, 2023);

        System.out.println("\n=== Application Executed Successfully ===");
    }
}
