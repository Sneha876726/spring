package com.spring.jdbc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.jdbc.dao.StudentDao;
import com.spring.jdbc.entites.Student;

public class AppMain {

    public static void main(String[] args) {

        ApplicationContext ctx =new AnnotationConfigApplicationContext(JdbcConfig.class);

        StudentDao studentDao = ctx.getBean("studentDao", StudentDao.class);

        Student student = new Student();
        student.setId(688888);
        student.setName("sjhs");
        student.setCity("ppppp");

        int result = studentDao.change(student);

        System.out.println("data changed " + result);
    }
}
