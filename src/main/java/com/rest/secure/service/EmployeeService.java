package com.rest.secure.service;

import com.rest.secure.dto.EmployeeDTO;
import com.rest.secure.entity.Employee;
import com.rest.secure.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeDTO save(EmployeeDTO dto) {
        Employee e = new Employee();
        e.setName(dto.name());
        e.setEmail(dto.email());
        e.setRole(dto.role());
        return map(repo.save(e));
    }
    public List<EmployeeDTO> getAll() {
        return repo.findAll().stream().map(this::map).toList();
    }
    private EmployeeDTO map(Employee e) {
        return new EmployeeDTO(e.getId(), e.getName(), e.getEmail(), e.getRole());
    }
}
