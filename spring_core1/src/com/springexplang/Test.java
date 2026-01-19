package com.springexplang;



import java.awt.image.renderable.ContextualRenderedImageFactory;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
		ApplicationContext ctx=new ClassPathXmlApplicationContext("com/springexplang/springexpressionlanguage.xml");
		Demo d1=ctx.getBean("demo",Demo.class);
		System.out.println(d1);
		
	}

}
