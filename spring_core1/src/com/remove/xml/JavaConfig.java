package com.remove.xml;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages ="com.remove.xml")
public class JavaConfig {
	
	@Bean
	public Student getStudent() {
		Student ctx=new Student();
		return ctx;
		
	}

}
