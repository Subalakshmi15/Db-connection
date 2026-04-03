package com.example.DBDemo.Controller;

import com.example.DBDemo.Service.StudentService;
import com.example.DBDemo.Student;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    @GetMapping("/hello")
    String sayHello(){
        return "Hello!!! Welcone...";
    }

    @PostMapping("/create")
   public ResponseEntity<Student>  addStudent (@RequestBody Student student){
        Student add=studentService.addStudent(student);
        return ResponseEntity.ok(add);
    }
    @GetMapping("/students")
    public ResponseEntity<List<Student>>  getAll(){
       List<Student> studentsList =studentService.getStudents();
        return ResponseEntity.ok(studentsList);
    }
   @GetMapping("/student")
    public ResponseEntity<Student> getById(@RequestParam int id){
     Student student=studentService.getStudent(id);
    return ResponseEntity.ok(student);
    }
    @GetMapping("/studentbyID")
    public ResponseEntity<Student> getById2(@PathParam("id") int id){
        Student student=studentService.getStudent(id);
        return ResponseEntity.ok(student);
    }
    @DeleteMapping("/deleteStudent")
    public void deleteById(@RequestParam int id){
        studentService.deleteStudent(id);
    }
    @PutMapping("/updateStudent")
    public void UpdateById(@RequestParam int id){
        studentService.updateStudent(id);
    }
}