package com.example.ScienceStudentResultPortal.repository;

import com.example.ScienceStudentResultPortal.student.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
