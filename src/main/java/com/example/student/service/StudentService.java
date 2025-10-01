package com.example.student.service;

import com.example.student.dtos.StudentDTO;
import com.example.student.dtos.StudentMapper;
import com.example.student.dtos.request.StudentCreateRequest;
import com.example.student.dtos.response.StudentCreateResponse;
import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    @PersistenceContext
    private final EntityManager entityManager;

    @Autowired
    public StudentService(StudentRepository studentRepository, EntityManager entityManager) {
        this.studentRepository = studentRepository;
        this.entityManager = entityManager;
    }

//    public StudentDTO createStudent(StudentDTO studentDto){
//        Student student = StudentMapper.dtoToEntity(studentDto);
//        Student savedStudent = studentRepository.save(student);
//        return StudentMapper.entityToDto(savedStudent);
//    }
    @Transactional
    public StudentCreateResponse createStudent(StudentCreateRequest studentCreateRequest){
        Student student = StudentMapper.dtoToEntityCreate(studentCreateRequest);
        Student savedStudent = studentRepository.save(student);
        return StudentMapper.entityToDtoCreate(savedStudent);
    }

    public StudentDTO findByID(String id){
        return studentRepository.findById(id)
                .map(StudentMapper::entityToDto)
                .orElse(null);
    }

    public void deleteByID(String id){
        studentRepository.deleteById(id);
    }

    public Optional<Student> findByUsername(String username){
        return studentRepository.findByUsername(username);
    }

    public Optional<Student> findByUsernameOrEmail(String username, String email){
        return studentRepository.findByUsernameOrEmail(username, email);
    }

//    public List<Student> getAll(){
//        return entityManager.createNativeQuery("SELECT s FROM Student s WHERE s.age > :age", Student.class)
//                .setParameter("age", 10).getResultList();
//    }

//    public List<Student> getAll() {
//        String sql = """
//        SELECT id, username, password, email, age
//        FROM students
//        WHERE age > :age
//    """;
//        return entityManager
//                .createNativeQuery(sql, Student.class)
//                .setParameter("age", 10)
//                .getResultList();
//    }

    public List<StudentDTO> getAll(){
        return studentRepository.findAll().stream()
                .map(StudentMapper::entityToDto)
                .collect(Collectors.toList());

    }

    public List<Student> getAllJpql(){
        return entityManager.createNamedQuery("Student.findOver25", Student.class)
                .setParameter("age", 25).getResultList();
    }

}
