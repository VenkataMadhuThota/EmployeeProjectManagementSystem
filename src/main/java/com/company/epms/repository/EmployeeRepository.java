package com.company.epms.repository;

import com.company.epms.entity.Department;
import com.company.epms.entity.Employee;
import com.company.epms.entity.Employee.EmploymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(String email);
    Optional<Employee> findByEmployeeCode(String employeeCode);
    List<Employee> findByDepartment(Department department);
    List<Employee> findByDepartment_DepartmentId(Long departmentId);
    List<Employee> findByManager(Employee manager);
    List<Employee> findByManager_EmployeeId(Long managerId);
    List<Employee> findByEmploymentStatus(EmploymentStatus status);
    List<Employee> findByProjects_ProjectId(Long projectId);
    List<Employee> findByDesignation(String designation);
    boolean existsByEmail(String email);
    boolean existsByEmployeeCode(String employeeCode);
}