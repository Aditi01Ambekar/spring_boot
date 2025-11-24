package com.tka.springboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.springboot.dao.CricketStaffDao;
import com.tka.springboot.entity.CricketStaff;

@Service
public class CricketStaffService {

	@Autowired
	CricketStaffDao dao;
	
	
	
	public String insertCricketStaff(CricketStaff staff)
	{
		return dao.insertCricketStaff(staff);
		
	}
//	public List<CricketStaff> getAllStaff()
//	{
//		return dao.getAllStaff();
//	}
}

