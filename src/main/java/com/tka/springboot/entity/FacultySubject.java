package com.tka.springboot.entity;

public class FacultySubject {

	int fid;
	String facultysub;
	String name;
	int salary;
	String experience;
	
	public FacultySubject(int fid, String facultysub, String name, int salary, String experience) {
		super();
		this.fid = fid;
		this.facultysub = facultysub;
		this.name = name;
		this.salary = salary;
		this.experience = experience;
	}

	public FacultySubject() {
		super();
		// TODO Auto-generated constructor stub
		
	}

	public int getFid() {
		return fid;
	}

	public void setFid(int fid) {
		this.fid = fid;
	}

	public String getFacultysub() {
		return facultysub;
	}

	public void setFacultysub(String facultysub) {
		this.facultysub = facultysub;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public String getExperience() {
		return experience;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	}
}

	
	