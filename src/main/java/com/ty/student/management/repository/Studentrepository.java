package com.ty.student.management.repository;

import com.ty.student.management.entity.Student;
import com.ty.student.management.service.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Studentrepository extends JpaRepository<Student, Long> {


    Student findByNameAndPassword(String name, String password);
}