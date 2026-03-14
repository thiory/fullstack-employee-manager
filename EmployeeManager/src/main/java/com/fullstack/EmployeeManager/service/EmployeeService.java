package com.fullstack.EmployeeManager.service;

import com.fullstack.EmployeeManager.exception.UserNotFoundException;
import com.fullstack.EmployeeManager.model.Employee;
import com.fullstack.EmployeeManager.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee addEmployee(Employee employee){
        employee.setEmployeeCode(UUID.randomUUID().toString());
        return employeeRepository.save(employee);

    }


    public List<Employee> findAllEmployees(){
        return employeeRepository.findAll();
    }

    public Employee updateEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public void deleteEmployee(long id){
        employeeRepository.deleteEmployeeById(id);
        //the method does not exist but spring create the query
        //by the way we name the method : query methode ie Delete Employee where id = id;
    }

    public Employee findEmployeeById(long id) {
        return employeeRepository.findEmployeeById(id).orElseThrow(() ->new UserNotFoundException("User by id" + id + "was not found"));
    }

    }