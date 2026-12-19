package com.example.Practice.controller;

import com.example.Practice.entity.Student;
import com.example.Practice.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/student")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    //read
    @GetMapping
    public ResponseEntity<Student> getData(@RequestParam Long id){
        Student studentReq=studentService.getStudent(id);
        if(studentReq==null) return ResponseEntity.notFound().build();
        return ResponseEntity.status(200).body(studentReq);
    }

    // Read All
    @GetMapping("/all")
    public ResponseEntity<List<Student>> getAllData() {
        List<Student> students = studentService.getAllStudent();
        return ResponseEntity.ok(students);
    }

    //create
    @PostMapping
    public ResponseEntity<Student> createdata(@RequestBody Student studentR){
        studentR.setDeleted(false);
        Student studentReq = studentService.createData(studentR);
        return ResponseEntity.status(200).body(studentReq);
    }

    //delete
    @DeleteMapping("delete-soft")
    public ResponseEntity<String> deleteData(@RequestParam Long id){
      boolean deleted=studentService.deleteStudent(id);
      if(!deleted) return ResponseEntity.notFound().build();
      return ResponseEntity.ok("Student deleted successfully");
    }

    //update
    @PutMapping("/update")
    public ResponseEntity<Student> updateData(@RequestParam Long id, @RequestBody Student student){
        Student updated = studentService.updateStudent(id, student);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    //Search by name
    @GetMapping("/search/name")
    public ResponseEntity<List<Student>> searchStudent(@RequestParam String name) {
        List<Student> students = studentService.findByName(name);
        return ResponseEntity.ok(students);
    }

    //Search by age
    @GetMapping("/age")
    public ResponseEntity<List<Student>> filterByAge(@RequestParam Integer age){
        List<Student> students=studentService.filterByAge(age);
        if(students.isEmpty()) return ResponseEntity.notFound().build();
        return ResponseEntity.status(200).body(students);
    }


}

