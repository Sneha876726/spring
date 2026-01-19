package com.stereotype;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.core.MasterCard;

public class Main {
       public static void main(String[] args) {
		
    	   ApplicationContext ctx=new ClassPathXmlApplicationContext("com/stereotype/stereo.xml");
    	   
    	   Student student=ctx.getBean("ob",Student.class);
    	   System.out.println(student);
	}
}
