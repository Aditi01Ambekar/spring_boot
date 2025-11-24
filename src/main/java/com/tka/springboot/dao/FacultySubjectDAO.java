package com.tka.springboot.dao;

import java.util.ArrayList;

import org.springframework.stereotype.Repository;

import com.tka.springboot.entity.FacultySubject;

@Repository
public class FacultySubjectDAO {

	public ArrayList<FacultySubject> getAllFacultyNames()
	
	{
		ArrayList<FacultySubject> flist = new ArrayList<>();
		flist.add(new FacultySubject(1,"React","Aditi",45000,"2yr"));
		flist.add(new FacultySubject(2,"Java","Neha",75000,"2yr"));
		flist.add(new FacultySubject(3,"Angular","Isha",95000,"2yr"));
		flist.add(new FacultySubject(4,"React","Sanika",21000,"2yr"));
		flist.add(new FacultySubject(5,"React","Shreya",65000,"2yr"));
		return flist;
		
		
		
		
	}
	
}
