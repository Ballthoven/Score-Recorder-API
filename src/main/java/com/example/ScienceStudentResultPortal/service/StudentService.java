//This is for Business Logic



package com.example.ScienceStudentResultPortal.service;

import com.example.ScienceStudentResultPortal.repository.StudentRepository;
import com.example.ScienceStudentResultPortal.student.Student;
import com.example.ScienceStudentResultPortal.studentdto.StudentDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;
    //Updating The Student Data
    public Student updateStudent(Long id, StudentDTO studentDTO) {
        Student existingStudent = studentRepository.
                findById(id).
                orElseThrow(() -> new RuntimeException("Student with id : " + id + " not found"));
        if (studentDTO.getEmail() != null && !studentDTO.getEmail().equals(existingStudent.getEmail())) {
            validateEmail(studentDTO.getEmail());
            existingStudent.setEmail(studentDTO.getEmail());
        }

        if (studentDTO.getGeography() != null) {
            existingStudent.setGeography(studentDTO.getGeography());
        }
        if (studentDTO.getMathematics() != null) {
            existingStudent.setMathematics(studentDTO.getMathematics());
        }
        if (studentDTO.getChemistry() != null) {
            existingStudent.setChemistry(studentDTO.getChemistry());
        }
        if (studentDTO.getPhysics() != null) {
            existingStudent.setPhysics(studentDTO.getPhysics());
        }
        if (studentDTO.getEnglish() != null) {
            existingStudent.setEnglish(studentDTO.getEnglish());
        }
        if (studentDTO.getBiology() != null) {
            existingStudent.setBiology(studentDTO.getBiology());
        }
        if (studentDTO.getEconomics() != null) {
            existingStudent.setEconomics(studentDTO.getEconomics());
        }
        if (studentDTO.getGeology()!= null) {
            existingStudent.setGeology(studentDTO.getGeology());
        }
        if (studentDTO.getFrench() != null) {
            existingStudent.setFrench(studentDTO.getFrench());
        }

        return studentRepository.save(existingStudent);
    }

    private void validateEmail(String email) {
    }

    //Get all Students
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    // Create New Student
    public Student createStudent(Student student){
        return studentRepository.save(student);
    }

    // Get specific student
    public Student getStudentById(Long id){
        Optional<Student> student =  studentRepository.findById(id);
        return student.orElse(null);
    }

    //Deleting Student Record
    public void deleteStudentById(Long id){
        studentRepository.deleteById(id);
    }


}
