package com.fullstack.EmployeeManager.repository;

import com.fullstack.EmployeeManager.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{

    void deleteEmployeeById(long id);

    Optional<Employee> findEmployeeById(long id);
}
