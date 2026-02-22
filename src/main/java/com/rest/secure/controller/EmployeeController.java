package com.rest.secure.controller;

import com.rest.secure.dto.EmployeeDTO;
import com.rest.secure.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeDTO create(@RequestBody EmployeeDTO dto) {
        var saved = service.save(dto);
        return saved;
    }
    @GetMapping
    public List<EmployeeDTO> list() {
        return service.getAll();
    }
}
