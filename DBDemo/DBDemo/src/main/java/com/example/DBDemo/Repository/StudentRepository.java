package com.example.DBDemo.Repository;

import com.example.DBDemo.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}
