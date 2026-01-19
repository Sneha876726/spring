package com.spring.jdbc.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import com.spring.jdbc.entites.Student;

public class StudentDaoImpl implements StudentDao {

    private JdbcTemplate jdbcTemplate;

    // INSERT
    @Override
    public int insert(Student student) {
        String query = "insert into student(id,name,city) values(?,?,?)";
        return jdbcTemplate.update(
                query,
                student.getId(),
                student.getName(),
                student.getCity()
        );
    }

    // UPDATE
    @Override
    public int change(Student student) {
        String query = "update student set name=?, city=? where id=?";
        return jdbcTemplate.update(
                query,
                student.getName(),
                student.getCity(),
                student.getId()
        );
    }

    // Setter Injection
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
}
