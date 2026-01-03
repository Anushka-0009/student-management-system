package com.ty.student.management;


import com.ty.student.management.entity.Student;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;



@Data
public class Model {
    private long id;
    private String password;
    private String name;
    private int age;
    private String email;

}