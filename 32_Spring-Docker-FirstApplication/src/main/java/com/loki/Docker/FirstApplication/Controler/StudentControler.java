package com.loki.Docker.FirstApplication.Controler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.loki.Docker.FirstApplication.Entity.StudentEntity;

@RestController
@RequestMapping("/student")
public class StudentControler {
	
	private final Map<Long, StudentEntity> studentRegistry = new HashMap<>();
    private long idCounter = 1;

    // POST: Register a new student
    @PostMapping("/register")
    public StudentEntity registerStudent(@RequestBody StudentEntity student) {
        student.setId(idCounter++);
        studentRegistry.put(student.getId(), student);
        return student;
    }

    // GET: Fetch all students
    @GetMapping
    public List<StudentEntity> getAllStudents() {
        return new ArrayList<>(studentRegistry.values());
    }

    // DELETE: Remove a student by ID
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        if (studentRegistry.containsKey(id)) {
            studentRegistry.remove(id);
            return "Student with ID " + id + " deleted.";
        } else {
            return "Student with ID " + id + " not found.";
        }
        
       // System.out.println(".................Lokesh....!! ");
    }




}



