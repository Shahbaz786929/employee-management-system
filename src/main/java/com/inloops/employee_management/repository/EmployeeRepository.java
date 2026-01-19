package com.inloops.employee_management.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inloops.employee_management.entity.Employee;
import com.inloops.employee_management.entity.Status;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
		
	Optional<Employee> findByEmail(String email);

    List<Employee> findByStatus(Status status);
}
