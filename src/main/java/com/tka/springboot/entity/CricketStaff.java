package com.tka.springboot.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class CricketStaff {

	@Id
	int staffId;
	String staffName;
	int age;
	String Dept;
	int exp;
	
	public CricketStaff() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CricketStaff(int staffId, String staffName, int age, String dept, int exp) {
		super();
		this.staffId = staffId;
		this.staffName = staffName;
		this.age = age;
		Dept = dept;
		this.exp = exp;
	}

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getStaffName() {
		return staffName;
	}

	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getDept() {
		return Dept;
	}

	public void setDept(String dept) {
		Dept = dept;
	}

	public int getExp() {
		return exp;
	}

	public void setExp(int exp) {
		this.exp = exp;
	}
	
	
}
