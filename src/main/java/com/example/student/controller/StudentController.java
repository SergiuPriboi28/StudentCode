package com.example.student.controller;

import com.example.student.dtos.StudentDTO;
import com.example.student.dtos.request.StudentCreateRequest;
import com.example.student.dtos.response.StudentCreateResponse;
import com.example.student.model.Student;
import com.example.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:4200")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

//    @PostMapping("/createStudent")
//    public ResponseEntity<String> createStudent(@RequestBody StudentDTO studentRequest){
//        StudentDTO student = studentService.createStudent(studentRequest);
//        return ResponseEntity
//                .status(HttpStatus.CREATED)
//                .body("Student created successfully");
//        return studentService.createStudent(student);
//    }

    @PostMapping("/createStudent")
    public ResponseEntity<StudentCreateResponse> createStudent(@RequestBody StudentCreateRequest studentCreateRequest){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(studentService.createStudent(studentCreateRequest));
//        return studentService.createStudent(student);
    }

    @GetMapping("/findStudentByID/{id}")
    public StudentDTO findStudentByID(@PathVariable String id){
        return studentService.findByID(id);
    }

    @GetMapping("/helloWorld")
    public String helloWorld(){
        return "Hello World!";
    }

    @DeleteMapping("/deleteStudentByID/{id}")
    public ResponseEntity<Void> deleteStudentByID(@PathVariable String id){
        studentService.deleteByID(id);
        return ResponseEntity
                .noContent().build();
    }

    @GetMapping("/findStudentByUsername/{username}")
    public Optional<Student> findStudentByUsername(@PathVariable String username){
        return studentService.findByUsername(username);
    }

    @GetMapping("/findStudentByUsernameOrEmail")
    public ResponseEntity<Student> findStudentByUsernameOrEmail(@RequestParam String username, @RequestParam String email){
        return studentService.findByUsernameOrEmail(username, email)
                .map(ResponseEntity::ok)
                .orElseGet(()->ResponseEntity.notFound().build());
    }

    @GetMapping("/findStudentsAge")
    public List<StudentDTO> getAll(){
        return studentService.getAll();
    }

    @GetMapping("/findStudentsAgeJpql")
    public List<Student> getAllJpql(){
        return studentService.getAllJpql();
    }

}
