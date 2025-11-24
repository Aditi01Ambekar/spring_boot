package com.tka.springboot;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@ComponentScan(basePackages= {"com.mypack"})
@Component
public class Person {

	public void display()
	{
		System.out.println("Person class method calling.....");
	}
}
