package com.tka.springboot.controller;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tka.springboot.entity.Employee;

@RestController
public class Test {

	@RequestMapping("/")
	public String hello()
	{
		return "Hello World";
	}
	
	@RequestMapping("/home")
	public String home()
	{
		return "This is a home page";
	}
	
	@RequestMapping("/about")
	public String about()
	{
		return "Rade about the hello world";
	}
	
	@RequestMapping("/help")
	public String help()
	{
		return "Get help";
	}
	
	@GetMapping("/names")
	public ArrayList<String> getnames()
	{
		ArrayList<String> names = new ArrayList<>();
		names.add("Nisha");
		names.add("blake");
		names.add("Nituu");
		names.add("shreya");
		return names;
	}
	
	@GetMapping("/empnames")
	public ArrayList<Employee> getEmpNames()
	{
		ArrayList<Employee> enames = new ArrayList<>();
		enames.add(new Employee(1,"Raj",45000,10));
		enames.add(new Employee(2,"Rohit",3000,21));
		enames.add(new Employee(3,"Anvi",55000,19));
		return enames;
	}
	
}
