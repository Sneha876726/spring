package com.core.annotation;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AnnotationMain {

		public static void main(String[] args) {

			// Load Spring container
			ApplicationContext ctx =
				new ClassPathXmlApplicationContext("applicationContext.xml");

			// Get bean by id
			StudentData sd = ctx.getBean("st", StudentData.class);

			// Print data
			System.out.println(sd);
			System.out.println(sd.hashCode());
		}
	}

