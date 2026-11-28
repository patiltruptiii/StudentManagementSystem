package com.trupti.StudentManagementSystem.Controller;

import com.trupti.StudentManagementSystem.Entity.Student;
import com.trupti.StudentManagementSystem.Repository.StudentRepository;
import com.trupti.StudentManagementSystem.exception.StudentNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repository;

    // 1. Add Student (CREATE)
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return repository.save(student);
    }

    // 2. Get All Students (READ)
    @GetMapping
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // 3. Get Student By ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found"));
    }

    // 4. Update Student (UPDATE)
    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {

        Student existing = repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found"));

        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setAge(student.getAge());
        existing.setCourse(student.getCourse());

        return repository.save(existing);
    }

    // 5. Delete Student (DELETE)
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        Student student = repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found"));

        repository.delete(student);

        return "Student deleted successfully!";
    }
}
