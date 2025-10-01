package com.example.student.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Assignment {
    @Id
    private String id;
    private String name;
    private int credits;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "teacher_id"
    )
    private Teacher teacher;

}
