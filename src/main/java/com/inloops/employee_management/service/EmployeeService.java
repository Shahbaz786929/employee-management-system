package com.inloops.employee_management.service;

import java.util.List;
import com.inloops.employee_management.entity.Employee;

public interface EmployeeService {

    Employee addEmployee(Employee employee);

    Employee getEmployeeById(Long id);

    List<Employee> getActiveEmployees();

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);
}
