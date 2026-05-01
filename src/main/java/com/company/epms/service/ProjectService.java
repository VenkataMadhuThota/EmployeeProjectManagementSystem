package com.company.epms.service;

import com.company.epms.entity.Employee;
import com.company.epms.entity.Project;
import com.company.epms.entity.Project.ProjectStatus;
import com.company.epms.repository.EmployeeRepository;
import com.company.epms.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final EmployeeRepository employeeRepository;

    public Project createProject(Project project) {
        if (projectRepository.existsByProjectCode(project.getProjectCode())) {
            throw new RuntimeException("Project code already exists: " + project.getProjectCode());
        }
        System.out.println("Creating project: " + project.getProjectName());
        return projectRepository.save(project);
    }

    public Project assignProjectLead(Long projectId, Long employeeId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found: " + projectId));
        Employee lead = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found: " + employeeId));
        project.setProjectLead(lead);
        System.out.println("Assigned " + lead.getFirstName() + " as lead for " + project.getProjectName());
        return projectRepository.save(project);
    }

    public Project allocateEmployees(Long projectId, List<Long> employeeIds) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found: " + projectId));
        for (Long empId : employeeIds) {
            Employee employee = employeeRepository.findById(empId)
                    .orElseThrow(() -> new RuntimeException("Employee not found: " + empId));
            if (!project.getEmployees().contains(employee)) {
                project.getEmployees().add(employee);
                System.out.println("Allocated " + employee.getFirstName() + " to " + project.getProjectName());
            }
        }
        return projectRepository.save(project);
    }

    public Project markProjectCompleted(Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found: " + projectId));
        project.setProjectStatus(ProjectStatus.COMPLETED);
        System.out.println("Project COMPLETED: " + project.getProjectName());
        return projectRepository.save(project);
    }

    public Project markProjectOngoing(Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found: " + projectId));
        project.setProjectStatus(ProjectStatus.ONGOING);
        return projectRepository.save(project);
    }

    @Transactional(readOnly = true)
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<Project> getProjectsByStatus(ProjectStatus status) {
        return projectRepository.findByProjectStatus(status);
    }

    @Transactional(readOnly = true)
    public List<Project> getActiveProjects() {
        return projectRepository.findActiveProjects();
    }

    @Transactional(readOnly = true)
    public List<Project> getProjectsByEmployee(Long employeeId) {
        return projectRepository.findByEmployees_EmployeeId(employeeId);
    }
}