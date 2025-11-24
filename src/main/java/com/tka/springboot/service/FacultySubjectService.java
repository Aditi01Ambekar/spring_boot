package com.tka.springboot.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.springboot.dao.FacultySubjectDAO;
import com.tka.springboot.entity.FacultySubject;

@Service
public class FacultySubjectService {
	
	@Autowired
	FacultySubjectDAO dao;

	public ArrayList<FacultySubject> getAllFaculty()
	{
		ArrayList<FacultySubject> flist = new ArrayList<>();
		flist = dao.getAllFacultyNames();
		return flist;
		
	}
	public ArrayList<FacultySubject> getByFacultySubject()
			{
				ArrayList<FacultySubject> flist = new ArrayList<>();
				flist = dao.getAllFacultyNames();
				ArrayList<FacultySubject> filterList = new ArrayList<>();
				for(FacultySubject f : flist)
				{
					if(f.getFacultysub().equals("Java"))
					{
						filterList.add(f);
					}
				}
			return filterList;
}
	public FacultySubject getHigestSalaryFaculty()
	{
		ArrayList<FacultySubject> flist = new ArrayList<>();
		flist = dao.getAllFacultyNames();
		FacultySubject obj = new FacultySubject();
		int max=0;
		for(FacultySubject f : flist)
		{
			if(max < f.getSalary())
			{
				max = f.getSalary();
				obj.setFid(f.getFid());
				obj.setName(f.getName());
				obj.setSalary(f.getSalary());
				obj.setExperience(f.getExperience());
			}
		}
		return obj; 
}
	
	public int getByFacultySubjectCount()
	{
		ArrayList<FacultySubject> flist = new ArrayList<>();
		flist = dao.getAllFacultyNames();
		ArrayList<FacultySubject> filterList = new ArrayList<>();
		for(FacultySubject f : flist)
		{
			if(f.getFacultysub().equals("Java"))
			{
				filterList.add(f);
			}
		}
	return filterList.size();
}
}
