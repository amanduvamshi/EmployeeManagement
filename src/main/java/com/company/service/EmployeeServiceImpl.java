package com.company.service;

import com.company.entity.Employee;
import com.company.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository employeeRepository;


    @Override
    public Employee create(Employee e) {
        return employeeRepository.save(e);
    }

    @Override
    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee update(Long id, Employee e) {
      Employee existing = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found!"));
      existing.setName(e.getName());
      existing.setDepartment(e.getDepartment());
      existing.setEmail(e.getEmail());
      existing.setSalary(e.getSalary());
      return employeeRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        employeeRepository.deleteById(id);
    }
}
