package com.example.Sachin.repository;
import com.example.Sachin.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

////// Save to Db
@Repository
public interface StudentRepository  extends JpaRepository<Student,Long> {


}

