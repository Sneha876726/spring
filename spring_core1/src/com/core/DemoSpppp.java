package com.core;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DemoSpppp{

    public static void main(String[] args) {

        ApplicationContext  ctx = new ClassPathXmlApplicationContext("applicationContext.xml");

        StudentData sd = ctx.getBean("stud",StudentData.class);

        System.out.println(sd);

    }
}
