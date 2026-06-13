package edu.miu.cs.eregistrarwebapi.service;

import edu.miu.cs.eregistrarwebapi.model.Student;
import java.util.List;

public interface StudentService {
    List<Student> getAllStudents();
    Student registerStudent(Student student);
    Student getStudentById(Long id);
    Student updateStudent(Long id, Student updatedStudent);
    void deleteStudent(Long id);
}
