package com.example.student.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.Set;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "students", schema = "public")
@NamedQueries(
        {
                @NamedQuery(
                    name = "Student.findByEmail",
                    query = "SELECT s FROM Student s WHERE s.email = :email"
                ),
                @NamedQuery(
                    name = "Student.findOver25",
                    query = "SELECT s FROM Student s WHERE s.age > :age"
                )
        }
)
public class Student {
    @Id
    private String id;
    @Column(unique = true, nullable = false, updatable = false)
    private String username;
    private String password;
    @Email
    @NotBlank
    @Size(min=5, max = 30)
    private String email;
    @Min(18)
    @Max(65)
    private int age;
    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL) //studentProfile este mappat la obiectul student - din StudentProfile
    private StudentProfile studentProfile;

    @ManyToMany
    @JoinTable(
            name = "student_course",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> courses;

    @PrePersist
    public void generateId(){
        this.id = UUID.randomUUID().toString();
    }
}
