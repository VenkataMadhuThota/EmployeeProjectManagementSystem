package com.company.epms.service;

import com.company.epms.entity.Department;
import com.company.epms.entity.Employee;
import com.company.epms.repository.DepartmentRepository;
import com.company.epms.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public Department createDepartment(Department department) {
        if (departmentRepository.existsByDepartmentCode(department.getDepartmentCode())) {
            throw new RuntimeException("Department code already exists: " + department.getDepartmentCode());
        }
        System.out.println("Creating department: " + department.getDepartmentName());
        return departmentRepository.save(department);
    }

    public Employee assignEmployeeToDepartment(Long employeeId, Long departmentId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found: " + employeeId));
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found: " + departmentId));
        employee.setDepartment(department);
        return employeeRepository.save(employee);
    }

    @Transactional(readOnly = true)
    public List<Employee> listDepartmentEmployees(Long departmentId) {
        return employeeRepository.findByDepartment_DepartmentId(departmentId);
    }

    @Transactional(readOnly = true)
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found: " + id));
    }

    @Transactional(readOnly = true)
    public Department getDepartmentByCode(String code) {
        return departmentRepository.findByDepartmentCode(code)
                .orElseThrow(() -> new RuntimeException("Department not found: " + code));
    }
}