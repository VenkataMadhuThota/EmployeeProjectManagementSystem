package com.company.epms.runner;

import com.company.epms.entity.Department;
import com.company.epms.entity.Employee;
import com.company.epms.entity.Employee.EmploymentStatus;
import com.company.epms.entity.Project;
import com.company.epms.entity.Project.ProjectStatus;
import com.company.epms.service.DepartmentService;
import com.company.epms.service.EmployeeService;
import com.company.epms.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements ApplicationRunner {

    private final DepartmentService departmentService;
    private final EmployeeService employeeService;
    private final ProjectService projectService;

    @Override
    public void run(ApplicationArguments args) {

    	try
    	{
        System.out.println("\n========================================");
        System.out.println("   EPMS - Data Initialization Started");
        System.out.println("========================================\n");

        // Create Departments
        Department engineering = departmentService.createDepartment(
            Department.builder().departmentCode("DEPT-ENG")
                .departmentName("Engineering").location("Hyderabad").build());

        Department hr = departmentService.createDepartment(
            Department.builder().departmentCode("DEPT-HR")
                .departmentName("Human Resources").location("Bangalore").build());

        Department finance = departmentService.createDepartment(
            Department.builder().departmentCode("DEPT-FIN")
                .departmentName("Finance").location("Mumbai").build());

        // Create Employees
        Employee alice = employeeService.hireEmployee(Employee.builder()
            .employeeCode("EMP-001").firstName("Alice").lastName("Johnson")
            .email("alice@company.com").phoneNumber("9876543210")
            .designation("Engineering Manager").salary(new BigDecimal("150000"))
            .dateOfJoining(LocalDate.of(2019, 3, 15))
            .employmentStatus(EmploymentStatus.ACTIVE).build());

        Employee bob = employeeService.hireEmployee(Employee.builder()
            .employeeCode("EMP-002").firstName("Bob").lastName("Smith")
            .email("bob@company.com").phoneNumber("9876543211")
            .designation("Senior Developer").salary(new BigDecimal("120000"))
            .dateOfJoining(LocalDate.of(2020, 6, 1))
            .employmentStatus(EmploymentStatus.ACTIVE).build());

        Employee carol = employeeService.hireEmployee(Employee.builder()
            .employeeCode("EMP-003").firstName("Carol").lastName("Davis")
            .email("carol@company.com").phoneNumber("9876543212")
            .designation("Junior Developer").salary(new BigDecimal("75000"))
            .dateOfJoining(LocalDate.of(2022, 1, 10))
            .employmentStatus(EmploymentStatus.ACTIVE).build());

        Employee dan = employeeService.hireEmployee(Employee.builder()
            .employeeCode("EMP-004").firstName("Dan").lastName("Wilson")
            .email("dan@company.com").phoneNumber("9876543213")
            .designation("HR Manager").salary(new BigDecimal("110000"))
            .dateOfJoining(LocalDate.of(2018, 7, 20))
            .employmentStatus(EmploymentStatus.ACTIVE).build());

        Employee eva = employeeService.hireEmployee(Employee.builder()
            .employeeCode("EMP-005").firstName("Eva").lastName("Martinez")
            .email("eva@company.com").phoneNumber("9876543214")
            .designation("DevOps Engineer").salary(new BigDecimal("130000"))
            .dateOfJoining(LocalDate.of(2021, 4, 5))
            .employmentStatus(EmploymentStatus.ACTIVE).build());

        // Assign Departments
        employeeService.assignDepartment(alice.getEmployeeId(), engineering.getDepartmentId());
        employeeService.assignDepartment(bob.getEmployeeId(), engineering.getDepartmentId());
        employeeService.assignDepartment(carol.getEmployeeId(), engineering.getDepartmentId());
        employeeService.assignDepartment(dan.getEmployeeId(), hr.getDepartmentId());
        employeeService.assignDepartment(eva.getEmployeeId(), engineering.getDepartmentId());

        // Assign Managers (Self-referencing)
        employeeService.assignManager(bob.getEmployeeId(), alice.getEmployeeId());
        employeeService.assignManager(carol.getEmployeeId(), alice.getEmployeeId());
        employeeService.assignManager(eva.getEmployeeId(), alice.getEmployeeId());

        // Create Projects
        Project proj1 = projectService.createProject(Project.builder()
            .projectCode("PRJ-001").projectName("Customer Portal Redesign")
            .description("Redesigning the customer-facing web portal")
            .startDate(LocalDate.of(2024, 1, 1)).endDate(LocalDate.of(2024, 6, 30))
            .projectStatus(ProjectStatus.ONGOING).budget(new BigDecimal("500000")).build());

        Project proj2 = projectService.createProject(Project.builder()
            .projectCode("PRJ-002").projectName("Internal HR Automation")
            .description("Automating HR workflows")
            .startDate(LocalDate.of(2024, 3, 1)).endDate(LocalDate.of(2024, 9, 30))
            .projectStatus(ProjectStatus.PLANNED).budget(new BigDecimal("300000")).build());

        Project proj3 = projectService.createProject(Project.builder()
            .projectCode("PRJ-003").projectName("Cloud Migration")
            .description("Migrating services to AWS")
            .startDate(LocalDate.of(2023, 6, 1)).endDate(LocalDate.of(2023, 12, 31))
            .projectStatus(ProjectStatus.COMPLETED).budget(new BigDecimal("800000")).build());

        // Assign Project Leads
        projectService.assignProjectLead(proj1.getProjectId(), bob.getEmployeeId());
        projectService.assignProjectLead(proj2.getProjectId(), dan.getEmployeeId());
        projectService.assignProjectLead(proj3.getProjectId(), eva.getEmployeeId());

        // Allocate Employees to Projects
        projectService.allocateEmployees(proj1.getProjectId(),
            List.of(bob.getEmployeeId(), carol.getEmployeeId()));
        projectService.allocateEmployees(proj2.getProjectId(),
            List.of(dan.getEmployeeId(), carol.getEmployeeId()));
        projectService.allocateEmployees(proj3.getProjectId(),
            List.of(eva.getEmployeeId(), bob.getEmployeeId(), alice.getEmployeeId()));

        // Print Summary
        System.out.println("\n--- All Departments ---");
        departmentService.getAllDepartments().forEach(d ->
            System.out.println("  [" + d.getDepartmentCode() + "] " + d.getDepartmentName()));

        System.out.println("\n--- All Employees ---");
        employeeService.getAllEmployees().forEach(e ->
            System.out.println("  [" + e.getEmployeeCode() + "] " + e.getFirstName()
                + " | " + e.getDesignation() + " | " + e.getEmploymentStatus()));

        System.out.println("\n--- All Projects ---");
        projectService.getAllProjects().forEach(p ->
            System.out.println("  [" + p.getProjectCode() + "] " + p.getProjectName()
                + " | " + p.getProjectStatus()));

        System.out.println("\n--- Subordinates of Alice ---");
        employeeService.getSubordinates(alice.getEmployeeId()).forEach(e ->
            System.out.println("  " + e.getFirstName() + " - " + e.getDesignation()));

        System.out.println("\n--- Active Projects ---");
        projectService.getActiveProjects().forEach(p ->
            System.out.println("  " + p.getProjectName()));

        // Test status change
        employeeService.changeEmploymentStatus(carol.getEmployeeId(), EmploymentStatus.INACTIVE);

        System.out.println("\n========================================");
        System.out.println("   EPMS - Initialization Complete!");
        System.out.println("========================================\n");
    	}
    	 catch (Exception e) {
    	        System.out.println("ERROR OCCURRED:");
    	        e.printStackTrace();
    	    }
    }
}