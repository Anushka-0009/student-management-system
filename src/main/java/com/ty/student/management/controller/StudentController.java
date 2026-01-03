package com.ty.student.management.controller;

import com.ty.student.management.Exceptionhandler.Validation;
import com.ty.student.management.entity.Student;
import com.ty.student.management.response.ResponseHandler;
import com.ty.student.management.service.StudentModel;
import com.ty.student.management.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody StudentModel model) {
        StudentModel saved = studentService.register(model);
        return ResponseHandler.generate(saved, "User registered successfully", HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.ok("User with ID " + id + " deleted successfully.");
    }

    @GetMapping("/list")
    public ResponseEntity<List<Student>> getList() {
        List<Student> sampleList = studentService.getList();
        return ResponseEntity.ok(sampleList);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        Student user = studentService.find(id);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@RequestBody StudentModel studentModel, @PathVariable Long id) {

            Student updated = studentService.update(studentModel, id);
            return ResponseHandler.generate(updated, "User updated successfully", HttpStatus.OK);

    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody StudentModel studentModel) {

            studentService.login(studentModel);
            return ResponseHandler.generate(null, "Login successful", HttpStatus.OK);




    }
    @ExceptionHandler(value = Validation.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<?> handleValidation(Validation e) {
        return ResponseHandler.generate(e.getError(), "failed", HttpStatus.BAD_REQUEST);
    }
}
