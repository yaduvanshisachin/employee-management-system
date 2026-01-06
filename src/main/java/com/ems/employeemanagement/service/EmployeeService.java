package com.ems.employeemanagement.service;

import com.ems.employeemanagement.dto.AddEmployeeDto;
import com.ems.employeemanagement.dto.EmployeeDto;
import com.ems.employeemanagement.entity.Employee;
import java.util.List;

public interface EmployeeService {

    EmployeeDto saveEmployee(AddEmployeeDto addEmployeeDto);
    List<EmployeeDto> getAllEmployees();
    EmployeeDto getEmployeeById(Long id);
    EmployeeDto updateEmployee(Long id, AddEmployeeDto addEmployeeDto);
    void deleteEmployee(Long id);
}
