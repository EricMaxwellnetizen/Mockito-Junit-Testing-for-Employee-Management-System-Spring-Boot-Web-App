package com.htc.ems.Client;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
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
import com.htc.ems.service.StreamService;
import com.htc.ems.service.TrainingService;
import com.htc.ems.serviceImpl.AllocationServiceImpl;
import com.htc.ems.serviceImpl.EmployeeServiceImpl;
import com.htc.ems.serviceImpl.SkillServiceImpl;
import com.htc.ems.serviceImpl.StreamImpl;
import com.htc.ems.serviceImpl.TrainingServiceImpl;
import com.htc.ems.serviceImpl.Excel;
import com.htc.ems.serviceImpl.Serialise;

/**
 * Interactive client to exercise the serviceImpl package.
 *
 * Menu-driven, uses Scanner on System.in. Keep inputs simple.
 */
public class InteractiveClient {

    private final Scanner sc = new Scanner(System.in);

    private final EmployeeService empService = new EmployeeServiceImpl();
    private final SkillService skillService = new SkillServiceImpl();
    private final TrainingService trainingService = new TrainingServiceImpl();
    private final AllocationService allocationService = new AllocationServiceImpl();
    private final StreamService streamService = new StreamImpl(empService, trainingService, allocationService);

    public static void main(String[] args) {
        new InteractiveClient().run();
    }

    private void run() {
        printWelcome();
        boolean exit = false;
        while (!exit) {
            printMainMenu();
            String mainChoice = readLine("Enter category (number) or 0 to exit");
            switch (mainChoice.trim()) {
                case "0":
                    exit = true;
                    break;

                case "1": // Employee
                    handleEmployeeMenu();
                    break;

                case "2": // Skill
                    handleSkillMenu();
                    break;

                case "3": // Training
                    handleTrainingMenu();
                    break;

                case "4": // Allocation
                    handleAllocationMenu();
                    break;

                case "5": // Stream queries
                    handleStreamMenu();
                    break;

                case "6": // Excel
                    handleExcelMenu();
                    break;

                case "7": // Utilities (serialization)
                    handleUtilitiesMenu();
                    break;

                default:
                    System.out.println("Unknown category: " + mainChoice);
            }
            System.out.println();
        }
        System.out.println("Exiting. Goodbye.");
        sc.close();
    }

    private void printMainMenu() {
        System.out.println("\nMain categories:");
        System.out.println("0. Exit");
        System.out.println("1. Employee");
        System.out.println("2. Skill");
        System.out.println("3. Training");
        System.out.println("4. Allocation");
        System.out.println("5. Stream queries");
        System.out.println("6. Excel");
        System.out.println("7. Utilities (serialize/deserialize)");
    }

    // Employee submenu & handler
    private void handleEmployeeMenu() {
        while (true) {
            System.out.println("\nEmployee - choose an action:");
            System.out.println("b. Back to main menu");
            System.out.println("1. List all employees");
            System.out.println("2. Add employee");
            System.out.println("3. Update employee");
            System.out.println("4. Remove employee");
            System.out.println("5. View employee by ID");

            String choice = readLine("Employee> ");
            if (choice.equalsIgnoreCase("b")) return;
            switch (choice.trim()) {
                case "1": listAllEmployees(); break;
                case "2": addEmployee(); break;
                case "3": updateEmployee(); break;
                case "4": removeEmployee(); break;
                case "5": viewEmployeeById(); break;
                default: System.out.println("Unknown employee action: " + choice);
            }
        }
    }

    // Skill submenu & handler
    private void handleSkillMenu() {
        while (true) {
            System.out.println("\nSkill - choose an action:");
            System.out.println("b. Back to main menu");
            System.out.println("1. List all skills");
            System.out.println("2. Load skills from Skills.xlsx into DB");
            System.out.println("3. Create skill");
            System.out.println("4. Update skill");
            System.out.println("5. Remove skill");
            System.out.println("6. View skill by ID");
            System.out.println("7. Add skill to employee");
            System.out.println("8. Remove skills by employee ID");
            System.out.println("9. Export all skills to Skills.xlsx");

            String choice = readLine("Skill> ");
            if (choice.equalsIgnoreCase("b")) return;
            switch (choice.trim()) {
                case "1": listAllSkills(); break;
                case "2": loadSkillsFromExcel(); break;
                case "3": createSkill(); break;
                case "4": updateSkill(); break;
                case "5": removeSkill(); break;
                case "6": viewSkillById(); break;
                case "7": addSkillToEmployee(); break;
                case "8": removeSkillsByEmployeeId(); break;
                case "9": exportSkillsToExcel(); break;
                default: System.out.println("Unknown skill action: " + choice);
            }
        }
    }

    // Training submenu & handler
    private void handleTrainingMenu() {
        while (true) {
            System.out.println("\nTraining - choose an action:");
            System.out.println("b. Back to main menu");
            System.out.println("1. Create training");
            System.out.println("2. List all trainings");
            System.out.println("3. View training by ID");
            System.out.println("4. Update training");
            System.out.println("5. Remove training");

            String choice = readLine("Training> ");
            if (choice.equalsIgnoreCase("b")) return;
            switch (choice.trim()) {
                case "1": createTraining(); break;
                case "2": listAllTrainings(); break;
                case "3": viewTrainingById(); break;
                case "4": updateTraining(); break;
                case "5": removeTraining(); break;
                default: System.out.println("Unknown training action: " + choice);
            }
        }
    }

    // Allocation submenu & handler
    private void handleAllocationMenu() {
        while (true) {
            System.out.println("\nAllocation - choose an action:");
            System.out.println("b. Back to main menu");
            System.out.println("1. Create allocation");
            System.out.println("2. List all allocations");
            System.out.println("3. View allocation by ID");
            System.out.println("4. Update allocation");
            System.out.println("5. Remove allocation");

            String choice = readLine("Allocation> ");
            if (choice.equalsIgnoreCase("b")) return;
            switch (choice.trim()) {
                case "1": createAllocation(); break;
                case "2": listAllAllocations(); break;
                case "3": viewAllocationById(); break;
                case "4": updateAllocation(); break;
                case "5": removeAllocation(); break;
                default: System.out.println("Unknown allocation action: " + choice);
            }
        }
    }

    // Stream submenu & handler
    private void handleStreamMenu() {
        while (true) {
            System.out.println("\nStream - choose an action:");
            System.out.println("b. Back to main menu");
            System.out.println("1. Get employees by training ID");
            System.out.println("2. Get trainings for skill in Feb 2023");
            System.out.println("3. Get scores & status for an employee");
            System.out.println("4. Get employees by training sorted by score");
            System.out.println("5. Get trainings taken by a trainer");

            String choice = readLine("Stream> ");
            if (choice.equalsIgnoreCase("b")) return;
            switch (choice.trim()) {
                case "1": streamEmployeesByTraining(); break;
                case "2": streamTrainingsBySkillInFeb(); break;
                case "3": streamScoreAndStatusByEmployee(); break;
                case "4": streamEmployeesByTrainingSortedByScore(); break;
                case "5": streamTrainingsByTrainer(); break;
                default: System.out.println("Unknown stream action: " + choice);
            }
        }
    }

    // Excel submenu & handler
    private void handleExcelMenu() {
        while (true) {
            System.out.println("\nExcel - choose an action:");
            System.out.println("b. Back to main menu");
            System.out.println("1. Export completed trainings to Excel (CompletedTrainings.xlsx)");

            String choice = readLine("Excel> ");
            if (choice.equalsIgnoreCase("b")) return;
            switch (choice.trim()) {
                case "1": exportCompletedTrainings(); break;
                default: System.out.println("Unknown excel action: " + choice);
            }
        }
    }

    // Utilities (serialization) submenu & handler
    private void handleUtilitiesMenu() {
        while (true) {
            System.out.println("\nUtilities - choose an action:");
            System.out.println("b. Back to main menu");
            System.out.println("1. Serialize employee to file");
            System.out.println("2. Deserialize employee from file (and optionally add to DB)");
            System.out.println("3. Serialize skill to file");
            System.out.println("4. Deserialize skill from file (and optionally add to DB)");
            System.out.println("5. Serialize training to file");
            System.out.println("6. Deserialize training from file (and optionally add to DB)");
            System.out.println("7. Serialize allocation to file");
            System.out.println("8. Deserialize allocation from file (and optionally add to DB)");

            String choice = readLine("Utilities> ");
            if (choice.equalsIgnoreCase("b")) return;
            switch (choice.trim()) {
                case "1": serializeEmployee(); break;
                case "2": deserializeEmployee(); break;
                case "3": serializeSkill(); break;
                case "4": deserializeSkill(); break;
                case "5": serializeTraining(); break;
                case "6": deserializeTraining(); break;
                case "7": serializeAllocation(); break;
                case "8": deserializeAllocation(); break;
                default: System.out.println("Unknown utilities action: " + choice);
            }
        }
    }

    private void printWelcome() {
        System.out.println("=== Interactive EMS Client... ===");
        System.out.println("Here in this console  you can call all serviceImpl methods via the below menu. Enter number to pick an action.");
    }

    // Serialisation methods for Skill, Training, Allocation follow; implement below

    // Employee operations
    private void listAllEmployees() {
        List<Employee> list = empService.getAllEmployee();
        if (list == null || list.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        list.forEach(System.out::println);
    }

    private void addEmployee() {
        String id = readLine("Employee ID");
        String name = readLine("Name");
        LocalDate doj = readDate("Date of joining (YYYY-MM-DD)");
        String designation = readLine("Designation");
        String department = readLine("Department");
        String skillsCsv = readLine("Skill IDs (comma-separated, optional)");
        List<Skill> skills = parseSkillIds(skillsCsv);
        Employee emp = skills.isEmpty() ? new Employee(id, name, doj, designation, department)
                : new Employee(id, name, doj, designation, department, skills);
        boolean ok = empService.addEmployee(emp);
        System.out.println(ok ? "Employee added." : "Failed to add employee.");
    }

    private void updateEmployee() {
        String id = readLine("Employee ID to update");
        Employee existing = empService.getEmpById(id);
        if (existing == null) {
            System.out.println("Employee not found: " + id);
            return;			
        }
        String name = readLine(String.format("Name [%s]", existing.getName()));
        if (name.isBlank()) name = existing.getName();
        LocalDate doj = readDateOrDefault(String.format("Date of joining (YYYY-MM-DD) [%s]", existing.getDoj()), existing.getDoj());
        String designation = readLine(String.format("Designation [%s]", existing.getDesignation()));
        if (designation.isBlank()) designation = existing.getDesignation();
        String department = readLine(String.format("Department [%s]", existing.getDepartment()));
        if (department.isBlank()) department = existing.getDepartment();
        String skillsCsv = readLine("Skill IDs (comma-separated, optional)");
        List<Skill> skills = skillsCsv.isBlank() ? existing.getSkills() : parseSkillIds(skillsCsv);

        Employee updated = new Employee(id, name, doj, designation, department, skills);
        boolean ok = empService.updateEmployee(updated);
        System.out.println(ok ? "Employee updated." : "Failed to update employee.");
    }

    private void removeEmployee() {
        String id = readLine("Employee ID to remove");
        boolean ok = empService.removeEmployee(id);
        System.out.println(ok ? "Employee removed." : "Failed to remove employee (maybe not found)");
    }

    private void viewEmployeeById() {
        String id = readLine("Employee ID");
        Employee e = empService.getEmpById(id);
        if (e == null) System.out.println("Employee not found: " + id);
        else System.out.println(e);
    }

    // Skill operations
    private void listAllSkills() {
        try {
            List<Skill> skills = skillService.getAllSkills();
            if (skills == null || skills.isEmpty()) {
                System.out.println("No skills found.");
                return;
            }
            skills.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("Error fetching skills: " + e.getMessage());
        }
    }

    private void loadSkillsFromExcel() {
        boolean ok = skillService.loadSkillsFromExcelToDB();
        System.out.println(ok ? "Loaded skills from Skills.xlsx" : "Failed to load skills (check file/DB)");
    }

    private void createSkill() {
        String id = readLine("Skill ID");
        String desc = readLine("Description");
        try {
            boolean ok = skillService.createSkill(new Skill(id, desc));
            System.out.println(ok ? "Skill created." : "Failed to create skill.");
        } catch (SQLException e) {
            System.out.println("Error creating skill: " + e.getMessage());
        }
    }

    private void updateSkill() {
        String id = readLine("Skill ID to update");
        try {
            Skill existing = skillService.getskillById(id);
            if (existing == null) { System.out.println("Skill not found: " + id); return; }
            String desc = readLine(String.format("Description [%s]", existing.getDescription()));
            if (desc.isBlank()) desc = existing.getDescription();
            existing.setDescription(desc);
            boolean ok = skillService.updateSkill(existing);
            System.out.println(ok ? "Skill updated." : "Failed to update skill.");
        } catch (SQLException e) {
            System.out.println("Error updating skill: " + e.getMessage());
        }
    }

    private void removeSkill() {
        String id = readLine("Skill ID to remove");
        try {
            boolean ok = skillService.removeSkill(id);
            System.out.println(ok ? "Skill removed." : "Failed to remove skill.");
        } catch (SQLException e) {
            System.out.println("Error removing skill: " + e.getMessage());
        }
    }

    private void viewSkillById() {
        String id = readLine("Skill ID");
        try {
            Skill s = skillService.getskillById(id);
            if (s == null) System.out.println("Skill not found: " + id);
            else System.out.println(s);
        } catch (SQLException e) {
            System.out.println("Error fetching skill: " + e.getMessage());
        }
    }

    private void addSkillToEmployee() {
        String empId = readLine("Employee ID");
        String skillId = readLine("Skill ID");
        boolean ok = skillService.addSkillToEmployee(empId, skillId);
        System.out.println(ok ? "Skill added to employee." : "Failed to add skill to employee.");
    }

    private void removeSkillsByEmployeeId() {
        String empId = readLine("Employee ID to remove skills for");
        boolean ok = skillService.removeSkillsByEmployeeId(empId);
        System.out.println(ok ? "Employee skills removed." : "Failed to remove employee skills.");
    }

    private void exportSkillsToExcel() {
        try {
            List<Skill> skills = skillService.getAllSkills();
            if (skills == null || skills.isEmpty()) { System.out.println("No skills to export."); return; }
            Excel.writeCompletedTrainings(skills);
            System.out.println("Skills exported to Skills.xlsx");
        } catch (SQLException e) {
            System.out.println("Error retrieving skills: " + e.getMessage());
        }
    }

    // Training operations
    private void createTraining() {
        String id = readLine("Training ID");
        String description = readLine("Description");
        LocalDate start = readDate("Start date (YYYY-MM-DD)");
        LocalDate end = readDate("End date (YYYY-MM-DD)");
        String requestorId = readLine("Requestor Employee ID");
        String trainerId = readLine("Trainer Employee ID");
        String skillId = readLine("Skill ID");

        TrainingInput ti = new TrainingInput(id, description, start, end, requestorId, trainerId, skillId);
        try {
            boolean ok = trainingService.createTraining(ti);
            System.out.println(ok ? "Training created." : "Failed to create training.");
        } catch (SQLException e) {
            System.out.println("Error creating training: " + e.getMessage());
        }
    }

    private void listAllTrainings() {
        List<Training> list = trainingService.getAllTrainings();
        if (list == null || list.isEmpty()) {
            System.out.println("No trainings found.");
            return;
        }
        list.forEach(System.out::println);
    }

    private void viewTrainingById() {
        String id = readLine("Training ID");
        Training t = trainingService.getTrainingById(id);
        if (t == null) System.out.println("Training not found: " + id);
        else System.out.println(t);
    }

    private void updateTraining() {
        String id = readLine("Training ID to update");
        Training existing = trainingService.getTrainingById(id);
        if (existing == null) {
            System.out.println("Training not found: " + id);
            return;
        }
        String desc = readLine(String.format("Description [%s]", existing.getDescription()));
        if (desc.isBlank()) desc = existing.getDescription();
        LocalDate start = readDateOrDefault(String.format("Start date (YYYY-MM-DD) [%s]", existing.getStartdate()), existing.getStartdate());
        LocalDate end = readDateOrDefault(String.format("End date (YYYY-MM-DD) [%s]", existing.getEnddate()), existing.getEnddate());
        String reqId = readLine(String.format("Requestor ID [%s]", existing.getRequestor() != null ? existing.getRequestor().getId() : ""));
        if (reqId.isBlank() && existing.getRequestor() != null) reqId = existing.getRequestor().getId();
        String trainerId = readLine(String.format("Trainer ID [%s]", existing.getTrainer() != null ? existing.getTrainer().getId() : ""));
        if (trainerId.isBlank() && existing.getTrainer() != null) trainerId = existing.getTrainer().getId();
        String skillId = readLine(String.format("Skill ID [%s]", existing.getSkill() != null ? existing.getSkill().getId() : ""));
        if (skillId.isBlank() && existing.getSkill() != null) skillId = existing.getSkill().getId();

        // build updated Training object
        Training updated = new Training();
        updated.setId(id);
        updated.setDescription(desc);
        updated.setStartdate(start);
        updated.setEnddate(end);
        // resolve requestor/trainer/skill via services where possible
        Employee req = empService.getEmpById(reqId);
        Employee trainer = empService.getEmpById(trainerId);
        Skill skill = null;
        try { skill = skillService.getskillById(skillId); } catch (SQLException ignore) {}
        updated.setRequestor(req);
        updated.setTrainer(trainer);
        updated.setSkill(skill);

        boolean ok = trainingService.updateTraining(updated);
        System.out.println(ok ? "Training updated." : "Failed to update training.");
    }

    private void removeTraining() {
        String id = readLine("Training ID to remove");
        boolean ok = trainingService.removeTraining(id);
        System.out.println(ok ? "Training removed." : "Failed to remove training.");
    }

    // Allocation operations
    private void createAllocation() {
        String id = readLine("Allocation ID");
        String trainingId = readLine("Training ID");
        String employeeId = readLine("Employee ID");
        String status = readLine("Status");
        int score = readInt("Score (integer)");
        String remark = readLine("Remark");

        AllocationInput ai = new AllocationInput(id, trainingId, employeeId, status, score, remark);
        boolean ok = allocationService.createAllocation(ai);
        System.out.println(ok ? "Allocation created." : "Failed to create allocation.");
    }

    private void listAllAllocations() {
        List<Allocation> list = allocationService.getAllAllocations();
        if (list == null || list.isEmpty()) {
            System.out.println("No allocations found.");
            return;
        }
        list.forEach(System.out::println);
    }

    private void viewAllocationById() {
        String id = readLine("Allocation ID");
        Allocation a = allocationService.getAllocationById(id);
        if (a == null) System.out.println("Allocation not found: " + id);
        else System.out.println(a);
    }

    private void updateAllocation() {
        String id = readLine("Allocation ID to update");
        Allocation existing = allocationService.getAllocationById(id);
        if (existing == null) { System.out.println("Allocation not found: " + id); return; }

        String trainingId = readLine(String.format("Training ID [%s]", existing.getTraining() != null ? existing.getTraining().getId() : ""));
        if (trainingId.isBlank() && existing.getTraining() != null) trainingId = existing.getTraining().getId();
        String employeeId = readLine(String.format("Employee ID [%s]", existing.getEmployee() != null ? existing.getEmployee().getId() : ""));
        if (employeeId.isBlank() && existing.getEmployee() != null) employeeId = existing.getEmployee().getId();
        String status = readLine(String.format("Status [%s]", existing.getStatus()));
        if (status.isBlank()) status = existing.getStatus();
        String scoreStr = readLine(String.format("Score [%d]", existing.getScore()));
        int score = existing.getScore();
        try { if (!scoreStr.isBlank()) score = Integer.parseInt(scoreStr.trim()); } catch (NumberFormatException nfe) { System.out.println("Invalid score, keeping existing."); }
        String remark = readLine(String.format("Remark [%s]", existing.getRemark()));
        if (remark.isBlank()) remark = existing.getRemark();

        // create updated Allocation
        Allocation updated = new Allocation();
        updated.setId(id);
        Training t = trainingService.getTrainingById(trainingId);
        Employee e = empService.getEmpById(employeeId);
        updated.setTraining(t);
        updated.setEmployee(e);
        updated.setStatus(status);
        updated.setScore(score);
        updated.setRemark(remark);

        boolean ok = allocationService.updateAllocation(updated);
        System.out.println(ok ? "Allocation updated." : "Failed to update allocation.");
    }

    private void removeAllocation() {
        String id = readLine("Allocation ID to remove");
        boolean ok = allocationService.removeAllocation(id);
        System.out.println(ok ? "Allocation removed." : "Failed to remove allocation.");
    }

    // Stream queries
    private void streamEmployeesByTraining() {
        String trainingId = readLine("Training ID");
        List<Employee> employees = streamService.getEmployeesByTraining(trainingId);
        if (employees == null || employees.isEmpty()) {
            System.out.println("No employees found for training " + trainingId);
            return;
        }
        employees.forEach(System.out::println);
    }

    private void streamTrainingsBySkillInFeb() {
        String skillId = readLine("Skill ID");
        List<Training> trainings = streamService.getTrainingBySkillInFeb(skillId);
        if (trainings == null || trainings.isEmpty()) {
            System.out.println("No trainings found for skill " + skillId + " in Feb 2023");
            return;
        }
        trainings.forEach(System.out::println);
    }

    private void streamScoreAndStatusByEmployee() {
        String empId = readLine("Employee ID");
        List<Allocation> allocs = streamService.getScoreAndStatusByEmployee(empId);
        if (allocs == null || allocs.isEmpty()) {
            System.out.println("No allocations found for employee " + empId);
            return;
        }
        allocs.forEach(a -> System.out.println("Training: " + a.getTraining().getId() + " | Score: " + a.getScore() + " | Status: " + a.getStatus()));
    }

    private void streamEmployeesByTrainingSortedByScore() {
        String trainingId = readLine("Training ID");
        List<Employee> employees = streamService.getEmployeesByTrainingSortedByScore(trainingId);
        if (employees == null || employees.isEmpty()) {
            System.out.println("No employees found for training " + trainingId);
            return;
        }
        employees.forEach(System.out::println);
    }

    private void streamTrainingsByTrainer() {
        String trainerId = readLine("Trainer Employee ID");
        List<Training> trainings = streamService.getTrainingsByTrainer(trainerId);
        if (trainings == null || trainings.isEmpty()) {
            System.out.println("No trainings found for trainer " + trainerId);
            return;
        }
        trainings.forEach(System.out::println);
    }

    private void exportCompletedTrainings() {
        String monthStr = readLine("Month (number 1-12)");
        int year = readInt("Year (e.g. 2023)");
        try {
            int m = Integer.parseInt(monthStr.trim());
            Month month = Month.of(m);
            Excel.writeCompletedTrainings(month, year);
            System.out.println("Export attempted. Check CompletedTrainings.xlsx");
        } catch (Exception e) {
            System.out.println("Invalid month or error exporting: " + e.getMessage());
        }
    }

    // Serialisation operations
    private void serializeEmployee() {
        String empId = readLine("Employee ID to serialize");
        Employee e = empService.getEmpById(empId);
        if (e == null) { System.out.println("Employee not found: " + empId); return; }
        String defaultPath = "employee_" + empId + ".ser";
        String path = readLine("Output file path (leave empty for '" + defaultPath + "')");
        if (path.isBlank()) path = defaultPath;
        try {
            Serialise.serializeEmployee(e, path);
            System.out.println("Employee serialized to: " + path);
        } catch (Exception ex) {
            System.out.println("Failed to serialize employee: " + ex.getMessage());
        }
    }

    private void deserializeEmployee() {
        String path = readLine("Path to serialized employee file");
        if (path.isBlank()) { System.out.println("Path cannot be empty"); return; }
        try {
            Employee e = Serialise.deserializeEmployee(path);
            if (e == null) { System.out.println("No employee read from file"); return; }
            System.out.println("Deserialized employee: " + e);
            String add = readLine("Add this employee to DB? (y/N)");
            if (add.equalsIgnoreCase("y") || add.equalsIgnoreCase("yes")) {
                boolean ok = empService.addEmployee(e);
                System.out.println(ok ? "Employee added to DB." : "Failed to add employee to DB.");
            }
        } catch (Exception ex) {
            System.out.println("Failed to deserialize employee: " + ex.getMessage());
        }
    }

    private void serializeSkill() {
        String skillId = readLine("Skill ID to serialize");
        Skill s = null;
        try {
            s = skillService.getskillById(skillId);
        } catch (SQLException sqe) {
            System.out.println("Error fetching skill: " + sqe.getMessage());
            return;
        }
        if (s == null) { System.out.println("Skill not found: " + skillId); return; }
        String defaultPath = "skill_" + skillId + ".ser";
        String path = readLine("Output file path (leave empty for '" + defaultPath + "')");
        if (path.isBlank()) path = defaultPath;
        try {
            Serialise.serializeSkill(s, path);
            System.out.println("Skill serialized to: " + path);
        } catch (Exception ex) {
            System.out.println("Failed to serialize skill: " + ex.getMessage());
        }
    }

    private void deserializeSkill() {
        String path = readLine("Path to serialized skill file");
        if (path.isBlank()) { System.out.println("Path cannot be empty"); return; }
        try {
            Skill s = Serialise.deserializeSkill(path);
            if (s == null) { System.out.println("No skill read from file"); return; }
            System.out.println("Deserialized skill: " + s);
            String add = readLine("Add this skill to DB? (y/N)");
            if (add.equalsIgnoreCase("y") || add.equalsIgnoreCase("yes")) {
                try {
                    boolean ok = skillService.createSkill(s);
                    System.out.println(ok ? "Skill added to DB." : "Failed to add skill to DB.");
                } catch (SQLException sqe) {
                    System.out.println("Error adding skill to DB: " + sqe.getMessage());
                }
            }
        } catch (Exception ex) {
            System.out.println("Failed to deserialize skill: " + ex.getMessage());
        }
    }

    private void serializeTraining() {
        String trainingId = readLine("Training ID to serialize");
        Training t = trainingService.getTrainingById(trainingId);
        if (t == null) { System.out.println("Training not found: " + trainingId); return; }
        String defaultPath = "training_" + trainingId + ".ser";
        String path = readLine("Output file path (leave empty for '" + defaultPath + "')");
        if (path.isBlank()) path = defaultPath;
        try {
            Serialise.serializeTraining(t, path);
            System.out.println("Training serialized to: " + path);
        } catch (Exception ex) {
            System.out.println("Failed to serialize training: " + ex.getMessage());
        }
    }

    private void deserializeTraining() {
        String path = readLine("Path to serialized training file");
        if (path.isBlank()) { System.out.println("Path cannot be empty"); return; }
        try {
            Training t = Serialise.deserializeTraining(path);
            if (t == null) { System.out.println("No training read from file"); return; }
            System.out.println("Deserialized training: " + t);
            String add = readLine("Add this training to DB? (y/N)");
            if (add.equalsIgnoreCase("y") || add.equalsIgnoreCase("yes")) {
                // map Training -> TrainingInput
                String reqId = t.getRequestor() != null ? t.getRequestor().getId() : "";
                String trainerId = t.getTrainer() != null ? t.getTrainer().getId() : "";
                String skillId = t.getSkill() != null ? t.getSkill().getId() : "";
                TrainingInput ti = new TrainingInput(
                        t.getId(),
                        t.getDescription(),
                        t.getStartdate(),
                        t.getEnddate(),
                        reqId,
                        trainerId,
                        skillId
                );
                try {
                    boolean ok = trainingService.createTraining(ti);
                    System.out.println(ok ? "Training added to DB." : "Failed to add training to DB.");
                } catch (SQLException sqe) {
                    System.out.println("Error adding training to DB: " + sqe.getMessage());
                }
            }
        } catch (Exception ex) {
            System.out.println("Failed to deserialize training: " + ex.getMessage());
        }
    }

    private void serializeAllocation() {
        String allocationId = readLine("Allocation ID to serialize");
        Allocation a = allocationService.getAllocationById(allocationId);
        if (a == null) { System.out.println("Allocation not found: " + allocationId); return; }
        String defaultPath = "allocation_" + allocationId + ".ser";
        String path = readLine("Output file path (leave empty for '" + defaultPath + "')");
        if (path.isBlank()) path = defaultPath;
        try {
            Serialise.serializeAllocation(a, path);
            System.out.println("Allocation serialized to: " + path);
        } catch (Exception ex) {
            System.out.println("Failed to serialize allocation: " + ex.getMessage());
        }
    }

    private void deserializeAllocation() {
        String path = readLine("Path to serialized allocation file");
        if (path.isBlank()) { System.out.println("Path cannot be empty"); return; }
        try {
            Allocation a = Serialise.deserializeAllocation(path);
            if (a == null) { System.out.println("No allocation read from file"); return; }
            System.out.println("Deserialized allocation: " + a);
            String add = readLine("Add this allocation to DB? (y/N)");
            if (add.equalsIgnoreCase("y") || add.equalsIgnoreCase("yes")) {
                // map Allocation -> AllocationInput
                String trainingId = a.getTraining() != null ? a.getTraining().getId() : "";
                String employeeId = a.getEmployee() != null ? a.getEmployee().getId() : "";
                AllocationInput ai = new AllocationInput(
                        a.getId(),
                        trainingId,
                        employeeId,
                        a.getStatus(),
                        a.getScore(),
                        a.getRemark()
                );
                boolean ok = allocationService.createAllocation(ai);
                System.out.println(ok ? "Allocation added to DB." : "Failed to add allocation to DB.");
            }
        } catch (Exception ex) {
            System.out.println("Failed to deserialize allocation: " + ex.getMessage());
        }
    }

    // Helpers
    private List<Skill> parseSkillIds(String csv) {
        if (csv == null || csv.isBlank()) return new ArrayList<>();
        return Arrays.stream(csv.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(id -> {
                    Skill sk = new Skill();
                    sk.setId(id);
                    return sk;
                })
                .collect(Collectors.toList());
    }

    private String readLine(String prompt) {
        System.out.print(prompt + ": ");
        String line = sc.nextLine();
        return line == null ? "" : line;
    }

    private int readInt(String prompt) {
        while (true) {
            String l = readLine(prompt);
            try {
                return Integer.parseInt(l.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            String l = readLine(prompt);
            try {
                return LocalDate.parse(l.trim());
            } catch (DateTimeParseException e) {
                System.out.println("Please enter date in YYYY-MM-DD format.");
            }
        }
    }

    private LocalDate readDateOrDefault(String prompt, LocalDate def) {
        String l = readLine(prompt + " (leave empty to keep)");
        if (l == null || l.isBlank()) return def;
        try {
            return LocalDate.parse(l.trim());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date; keeping existing value.");
            return def;
        }
    }
}
