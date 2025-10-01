package com.example.student.dtos.request;

import com.example.student.dtos.StudentProfileDTO;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentCreateRequest {
    @NotBlank
    private String username;
    @NotBlank
    private String password;
    @NotBlank
    @Email
    @Size(min = 10, max = 30)
    private String email;
    @Min(18)
    @Max(65)
    private int age;

    private StudentProfileDTO studentProfileDTO;

}
