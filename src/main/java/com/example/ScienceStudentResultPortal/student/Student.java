package com.example.ScienceStudentResultPortal.student;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)


    //Student Name and ID
    private Long id;
    private String Studentname;

    //Test Subject Scores
    private String email;


    private String geography;
    private String mathematics;
    private String physics;
    private String english;
    private String chemistry;
    private String biology;
    private String economics;
    private String french;
    private String geology;

}
