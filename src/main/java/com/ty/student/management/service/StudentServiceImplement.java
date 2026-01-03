package com.ty.student.management.service;


import com.ty.student.management.entity.Student;

import java.util.List;

public interface StudentServiceImplement {
    StudentModel register(StudentModel studentModel);
     void login(StudentModel studentModel);
     Student StudentFind(Long id);
     Student update ( StudentModel studentModel, Long id);
     List<Student> getList();
     void delete(Long id);
}
