package com.example.student.dtos;

import com.example.student.dtos.request.StudentCreateRequest;
import com.example.student.dtos.response.StudentCreateResponse;
import com.example.student.model.Student;
import com.example.student.model.StudentProfile;

import java.util.Collections;

public class StudentMapper {

    public static StudentDTO entityToDto(Student student){
        if (student == null) return null;
        return new StudentDTO(student.getId(), student.getUsername(), student.getEmail(), student.getPassword(), student.getAge());
    }

    public static Student dtoToEntity(StudentDTO studentDTO){

        if(studentDTO == null) return null;

        Student student = new Student();
        student.setAge(studentDTO.getAge());
        student.setUsername(studentDTO.getUsername());
        student.setPassword(studentDTO.getPassword());
        student.setEmail(studentDTO.getEmail());
        return student;
    }

    public static Student dtoToEntityCreate(StudentCreateRequest studentCreateRequest){
        if (studentCreateRequest == null) return null;
        Student student = new Student();
        student.setUsername(studentCreateRequest.getUsername());
        student.setPassword(studentCreateRequest.getPassword());
        student.setEmail(studentCreateRequest.getEmail());
        student.setAge(studentCreateRequest.getAge());

        StudentProfile studentProfile = new StudentProfile();
        studentProfile.setAddress(studentCreateRequest.getStudentProfileDTO().getAddress());
        studentProfile.setPhone(studentCreateRequest.getStudentProfileDTO().getPhone());
        studentProfile.setStudent(student); //pentru relatia bidirectionala - si student profile e legat de student

        student.setStudentProfile(studentProfile);

        student.setCourses(Collections.emptySet());

        return student;
    }

    public static StudentCreateResponse entityToDtoCreate(Student student){
        if(student == null) return null;

        Student student1 = new Student();
        student1.setUsername(student.getUsername());
        student1.setEmail(student.getEmail());
        student1.setAge(student.getAge());

        StudentProfileDTO studentProfileDTO = new StudentProfileDTO();

        studentProfileDTO.setAddress(student.getStudentProfile().getAddress());
        studentProfileDTO.setPhone(student.getStudentProfile().getPhone());

        return new StudentCreateResponse(
                student1.getUsername(),
                student1.getEmail(),
                student1.getAge(),
                studentProfileDTO
        );
    }
}
