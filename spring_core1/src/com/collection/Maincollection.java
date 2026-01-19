package com.collection;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Maincollection {

  public static void main(String[] args) {

	   ApplicationContext ctx= new ClassPathXmlApplicationContext("com/collection/collection.xml");

	   Emp emp = ctx.getBean("emp", Emp.class);
       System.out.println(emp);

}
}
