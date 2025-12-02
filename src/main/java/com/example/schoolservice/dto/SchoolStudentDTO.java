package com.example.schoolservice.dto;
import lombok.Data;

@Data
public class SchoolStudentDTO {
    private Long id;
    private String name;
    private String surname;
    private int age;
}