package org.intecbrussel.service;

import org.intecbrussel.model.StudentModel;
import org.intecbrussel.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class StudentService {
    private final StudentRepository studentRepository;
    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public List<StudentModel> getStudent() {
        return studentRepository.findAll();
    }
    public void addNewStudent(StudentModel student) {
        Optional<StudentModel> optionalStudent = studentRepository.findStudentModelByEmail(student.getEmail());
        if (optionalStudent.isPresent()) {
            throw new IllegalStateException("Student already exists");
        }
        studentRepository.save(student);
    }
    public void deleteStudent(Long studentId) {
        boolean exists = studentRepository.existsById(studentId);
        if (!exists) {
            throw new IllegalStateException("Student not exists");
        }
        studentRepository.deleteById(studentId);
    }
}
