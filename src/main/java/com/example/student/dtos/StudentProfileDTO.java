package com.example.student.dtos;

import com.example.student.model.StudentProfile;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentProfileDTO {
    @Size(max = 30)
    String phone;
    @Size(max = 300)
    String address;

}
