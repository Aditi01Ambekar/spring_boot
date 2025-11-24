package com.tka.springboot;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Configuration
public class MyConfig {

	@Bean("student1")
	public Student getStudent()
	{
		System.out.println("First Bean Student1 creating......");
		return new Student("First Bean");
	}
	
	@Bean("student2")
	@Lazy
	public Student getStudent1()
	{
		System.out.println("Second Bean Student2 creating...");
		return new Student("Second Bean");
	}
}
