package com.example.Practice.service;

import com.example.Practice.entity.Student;
import com.example.Practice.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    public Student getStudent(Long id){
        Optional<Student> data=studentRepository.findByIdAndDeletedIsFalse(id);
        if(data.isPresent()) return data.get();
        return null;
    }

    public List<Student> getAllStudent(){
        List<Student> allStudent=studentRepository.findAllByDeletedIsFalse();
        return allStudent;
    }

    public Student createData(Student student) {
        student.setDeleted(false);
        return studentRepository.save(student);
    }

    public boolean deleteStudent(Long id){
       Optional<Student> existingOpt= studentRepository.findByIdAndDeletedIsFalse(id);
       if(existingOpt.isEmpty()) return false;
       Student student=existingOpt.get();
       student.setDeleted(true);
       studentRepository.save(student);
       return true;
    }

    public Student updateStudent(Long id, Student updatedData) {
        Optional<Student> existingOpt = studentRepository.findByIdAndDeletedIsFalse(id);

        if (existingOpt.isEmpty()) {
            return null; // Student nahi mila ya deleted hai
        }

        Student existing = existingOpt.get();
        existing.setName(updatedData.getName());
        existing.setEmail(updatedData.getEmail());
        existing.setAge(updatedData.getAge());
        existing.setRollNo(updatedData.getRollNo());
        existing.setSubject(updatedData.getSubject());

        return studentRepository.save(existing);
    }

    public List<Student> findByName(String name){
        return studentRepository.findByNameContainingIgnoreCaseAndDeletedIsFalse(name);
    }

    public List<Student> filterByAge(Integer age){
        return studentRepository.findByAgeAndDeletedIsFalse(age);
    }
}
