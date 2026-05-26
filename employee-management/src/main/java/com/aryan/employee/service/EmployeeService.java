package com.aryan.employee.service;

import java.util.List;

import com.aryan.employee.dto.EmployeeRequestDTO;
import com.aryan.employee.dto.EmployeeResponseDTO;
import org.springframework.data.domain.Page;
public interface EmployeeService {

    EmployeeResponseDTO createEmployee(EmployeeRequestDTO requestDTO);

   /* List<EmployeeResponseDTO> getAllEmployees();*/
    Page<EmployeeResponseDTO> getAllEmployees(
            int page,
            int size,
            String sortBy,
            String direction
    );
    
    EmployeeResponseDTO getEmployeeById(Long id);

    EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO requestDTO);

    void deleteEmployee(Long id);
}