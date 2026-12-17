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
        studentReq.setDeleted(false); // Soft Delete
        Student studentRespose = studentRepository.save(studentReq);
        return studentRespose;

    }
// getOne
    public  Student getStudent(Long id) {
       Optional<Student> studentResp = studentRepository.findByIdAndDeletedIsFalse(id);

       if(studentResp.isPresent()) {
           return studentResp.get();
       }
       return   null;

    }
    // GetAlll

    public List<Student> getAllStudent() {
       List<Student> studentList= studentRepository.findByDeletedIsFalse();
       return studentList;

    }

// update Student
    public Student updateStudent(Long id, Student studentReq) {
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if(existingStudent.isEmpty()) {
            return null;
        }

        Student studentToSave=existingStudent.get();
        studentToSave.setName(studentReq.getName());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setDeleted(false);
       return   studentRepository.save(studentToSave);

    }

    // Delete Student
    public Boolean deleteStudent(Long id) {
       Boolean isStudent = studentRepository.existsById(id);
       if(!isStudent) {
           return false;
       }
       studentRepository.deleteById(id);
       return true;
    }

    // Soft deleted

    public  Boolean deleteSoft(Long id){
       Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

       if(existingStudent.isEmpty()) {
           return false;
       }
       Student studentToSave= existingStudent.get();

       studentToSave.setDeleted(true);
       studentRepository.save(studentToSave);
       return true;
    }
}

