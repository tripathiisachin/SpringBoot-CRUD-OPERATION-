package com.example.Sachin.service;
// business logic
// store db
import com.example.Sachin.model.Student;
import com.example.Sachin.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
// create
    public Student createStudent(Student studentReq) {
        Student studentRespose = studentRepository.save(studentReq);
        return studentRespose;

    }
// getOne
    public  Student getStudent(Long id) {
       Optional<Student> studentResp = studentRepository.findById(id);

       if(studentResp.isPresent()) {
           return studentResp.get();
       }
       return   null;

    }
    // GetAlll

    public List<Student> getAllStudent() {
       List<Student> studentList= studentRepository.findAll();
       return studentList;

    }

// updateStudent
    public Student updateStudent(Long id, Student studentReq) {
        Optional<Student> existingStudent = studentRepository.findById(id);

        if(existingStudent.isEmpty()) {
            return null;
        }

        Student studentToSave=existingStudent.get();
        studentToSave.setName(studentReq.getName());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setRollNo(studentReq.getRollNo());
       return   studentRepository.save(studentToSave);

    }

    // DeleteStudent
    public Boolean deleteStudent(Long id) {
       Boolean isStudent = studentRepository.existsById(id);
       if(!isStudent) {
           return false;
       }
       studentRepository.deleteById(id);
       return true;
    }
}

