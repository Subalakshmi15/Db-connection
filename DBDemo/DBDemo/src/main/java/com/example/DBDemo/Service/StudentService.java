package com.example.DBDemo.Service;

import com.example.DBDemo.Repository.StudentRepository;
import com.example.DBDemo.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    StudentRepository studentRepository;
    public  Student addStudent(Student student){
         return studentRepository.save(student);
    }

    public List<Student>  getStudents(){
        return studentRepository.findAll();
    }

    public Student getStudent(int id){
        return studentRepository.getReferenceById(id);
    }
    public void deleteStudent(int id){
         studentRepository.deleteById(id);
    }
    public Student updateStudent(int id){
        Student student = studentRepository.findById(id).get();
        student.setMark(50);
        studentRepository.save(student);
        return student;
    }
}
