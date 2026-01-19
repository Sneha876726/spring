package com.core.annotation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("st")
@Scope("singleton")
public class StudentData {
	@Value("10")
	private Integer id;
	@Value("sneha")
	private String name;
	@Override
	public String toString() {
		return "StudentData [id=" + id + ", name=" + name + "]";
	}

}
