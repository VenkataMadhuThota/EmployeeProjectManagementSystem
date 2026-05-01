package com.company.epms.service;

import com.company.epms.entity.Department;
import com.company.epms.entity.Employee;
import com.company.epms.entity.Employee.EmploymentStatus;
import com.company.epms.entity.Project;
import com.company.epms.repository.DepartmentRepository;
import com.company.epms.repository.EmployeeRepository;
import com.company.epms.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final ProjectRepository projectRepository;

    public Employee hireEmployee(Employee employee) {
        if (employeeRepository.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("Email already exists: " + employee.getEmail());
        }
        if (employeeRepository.existsByEmployeeCode(employee.getEmployeeCode())) {
            throw new RuntimeException("Employee code already exists: " + employee.getEmployeeCode());
        }
        System.out.println("Hiring: " + employee.getFirstName() + " " + employee.getLastName());
        return employeeRepository.save(employee);
    }

    public Employee assignDepartment(Long employeeId, Long departmentId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found: " + employeeId));
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found: " + departmentId));
        employee.setDepartment(department);
        System.out.println("Assigned " + employee.getFirstName() + " to " + department.getDepartmentName());
        return employeeRepository.save(employee);
    }

    public Employee assignManager(Long employeeId, Long managerId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found: " + employeeId));
        Employee manager = employeeRepository.findById(managerId)
                .orElseThrow(() -> new RuntimeException("Manager not found: " + managerId));
        if (employeeId.equals(managerId)) {
            throw new RuntimeException("Employee cannot be their own manager.");
        }
        employee.setManager(manager);
        System.out.println("Assigned manager " + manager.getFirstName() + " to " + employee.getFirstName());
        return employeeRepository.save(employee);
    }

    public Employee allocateToProject(Long employeeId, Long projectId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found: " + employeeId));
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found: " + projectId));
        if (!project.getEmployees().contains(employee)) {
            project.getEmployees().add(employee);
            projectRepository.save(project);
        }
        return employee;
    }

    public Employee removeFromProject(Long employeeId, Long projectId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found: " + employeeId));
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found: " + projectId));
        project.getEmployees().remove(employee);
        projectRepository.save(project);
        return employee;
    }

    public Employee changeEmploymentStatus(Long employeeId, EmploymentStatus status) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found: " + employeeId));
        employee.setEmploymentStatus(status);
        System.out.println("Status of " + employee.getFirstName() + " changed to " + status);
        return employeeRepository.save(employee);
    }

    @Transactional(readOnly = true)
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<Employee> getEmployeesByDepartment(Long departmentId) {
        return employeeRepository.findByDepartment_DepartmentId(departmentId);
    }

    @Transactional(readOnly = true)
    public List<Employee> getEmployeesByStatus(EmploymentStatus status) {
        return employeeRepository.findByEmploymentStatus(status);
    }

    @Transactional(readOnly = true)
    public List<Employee> getSubordinates(Long managerId) {
        return employeeRepository.findByManager_EmployeeId(managerId);
    }
}