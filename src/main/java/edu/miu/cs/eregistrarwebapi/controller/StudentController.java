package edu.miu.cs.eregistrarwebapi.controller;

import edu.miu.cs.eregistrarwebapi.model.Student;
import edu.miu.cs.eregistrarwebapi.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@CrossOrigin(origins = "*") // Allows connectivity if you build a Frontend app
public class StudentController {

    @Autowired
    private StudentService studentService;

    // 1. Get List of Students
    @GetMapping("/list")
    public ResponseEntity<List<Student>> getAllStudents() {
        return new ResponseEntity<>(studentService.getAllStudents(), HttpStatus.OK);
    }

    // 2. Register a New Student
    @PostMapping("/register")
    public ResponseEntity<Student> registerStudent(@Valid @RequestBody Student student) {
        Student savedStudent = studentService.registerStudent(student);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    // 3. Get Student by ID
    @GetMapping("/get/{studentId}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long studentId) {
        return new ResponseEntity<>(studentService.getStudentById(studentId), HttpStatus.OK);
    }

    // 4. Update Student
    @PutMapping("/update/{studentId}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long studentId, @Valid @RequestBody Student student) {
        Student updated = studentService.updateStudent(studentId, student);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // 5. Delete Student
    @DeleteMapping("/delete/{studentId}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long studentId) {
        studentService.deleteStudent(studentId);
        return new ResponseEntity<>("Student with ID " + studentId + " was successfully deleted.", HttpStatus.OK);
    }
}