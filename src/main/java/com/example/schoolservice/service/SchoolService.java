package com.example.schoolservice.service;

import com.example.schoolservice.client.StudentClient;
import com.example.schoolservice.dto.SchoolStudentDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SchoolService {

    private final StudentClient studentClient;

    public SchoolStudentDTO createStudent(SchoolStudentDTO dto) {
        System.out.println("School Service: Yeni tələbə əlavə edilir...");
        return studentClient.saveStudent(dto);
    }

    public List<SchoolStudentDTO> findAll() {
        return studentClient.getAllStudents();
    }

    public SchoolStudentDTO findById(Long id) {
        return studentClient.getStudentById(id);
    }

    public SchoolStudentDTO update(Long id, SchoolStudentDTO dto) {
        return studentClient.updateStudent(id, dto);
    }

    public void delete(Long id) {
        studentClient.deleteStudent(id);
    }
}