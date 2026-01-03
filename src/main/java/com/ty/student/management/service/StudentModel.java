package com.ty.student.management.service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentModel {
    private long id;
    private String password;
    private String name;
    private int age;
    private String email;

}
