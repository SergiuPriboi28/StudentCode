package com.example.student.dtos.response;

import com.example.student.dtos.StudentProfileDTO;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentCreateResponse {

    private String username;
    private String email;
    private int age;

    private StudentProfileDTO studentProfileDTO;
}
