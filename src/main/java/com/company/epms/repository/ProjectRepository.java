package com.company.epms.repository;

import com.company.epms.entity.Project;
import com.company.epms.entity.Project.ProjectStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    Optional<Project> findByProjectCode(String projectCode);
    List<Project> findByProjectStatus(ProjectStatus status);
    List<Project> findByEmployees_EmployeeId(Long employeeId);
    List<Project> findByProjectLead_EmployeeId(Long employeeId);
    boolean existsByProjectCode(String projectCode);

    default List<Project> findActiveProjects() {
        return findByProjectStatus(ProjectStatus.ONGOING);
    }
}