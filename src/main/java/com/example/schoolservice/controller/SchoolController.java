package com.example.schoolservice.controller;

import com.example.schoolservice.dto.SchoolStudentDTO;
import com.example.schoolservice.service.SchoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/school")
@RequiredArgsConstructor
public class SchoolController {

    private final SchoolService service;

    @PostMapping("/add")
    public SchoolStudentDTO addStudent(@RequestBody SchoolStudentDTO dto) {
        return service.createStudent(dto);
    }

    @GetMapping("/all")
    public List<SchoolStudentDTO> getStudents() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public SchoolStudentDTO getStudent(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/update/{id}")
    public SchoolStudentDTO updateStudent(@PathVariable Long id, @RequestBody SchoolStudentDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        service.delete(id);
        return "Tələbə silindi (ID: " + id + ")";
    }
}