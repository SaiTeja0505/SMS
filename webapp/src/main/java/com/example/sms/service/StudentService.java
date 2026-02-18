package com.example.sms.service;

import com.example.sms.model.Student;
import com.example.sms.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student save(Student s) { return repo.save(s); }
    public void delete(Integer id) { repo.deleteById(id); }
    public Optional<Student> findById(Integer id) { return repo.findById(id); }
    public List<Student> findAll() { return repo.findAll(); }
}
