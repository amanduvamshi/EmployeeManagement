package com.company.service;

import com.company.entity.Employee;

import java.util.List;

public interface EmployeeService {
    Employee create(Employee e);
    List<Employee> getAll();
    Employee update(Long id, Employee e);
    void delete(Long id);

}
