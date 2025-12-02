package com.example.schoolservice.client;

import com.example.schoolservice.dto.SchoolStudentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@FeignClient(name = "student-service", url = "http://localhost:8081/api/students")
public interface StudentClient {

    @PostMapping
    SchoolStudentDTO saveStudent(@RequestBody SchoolStudentDTO dto);

    @GetMapping
    List<SchoolStudentDTO> getAllStudents();

    @GetMapping("/{id}")
    SchoolStudentDTO getStudentById(@PathVariable("id") Long id);

    @PutMapping("/{id}")
    SchoolStudentDTO updateStudent(@PathVariable("id") Long id, @RequestBody SchoolStudentDTO dto);

    @DeleteMapping("/{id}")
    void deleteStudent(@PathVariable("id") Long id);
}