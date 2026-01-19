package com.spring.jdbc.dao;

import com.spring.jdbc.entites.Student;

public interface StudentDao {

    int insert(Student student);

    int change(Student student);   // UPDATE
}
