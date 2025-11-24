package com.tka.springboot.controller;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tka.springboot.entity.FacultySubject;
import com.tka.springboot.service.FacultySubjectService;

@RestController
public class FacultySubjectController {

	@Autowired
	FacultySubjectService service;
	
	@GetMapping("/getAllFacultyNames")
	public ArrayList<FacultySubject> getAllFaculty()
	{
		ArrayList<FacultySubject> flist = new ArrayList<>();
		flist = service.getAllFaculty();
		return flist;
		
	}
	@GetMapping("/getbyfacultysubject")
	public ArrayList<FacultySubject> getFacultyById()
	{
		ArrayList<FacultySubject> flist = new ArrayList<>();
		flist = service.getByFacultySubject();
		return flist;
	}
	
	@GetMapping("/getHighestSalaryFaculty")
	public FacultySubject gethHighestSalaryFaculty()
	{
		FacultySubject b = service.getHigestSalaryFaculty();
		return b;
	}
	
	@GetMapping("/getbyfacultysubjectcount")
	public int getByFacultySubjectCount()
	{
		int count = service.getByFacultySubjectCount();
		return count;
	}
}
