package com.tka.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tka.springboot.entity.CricketStaff;
import com.tka.springboot.service.CricketStaffService;

@RestController
public class CricketStaffController {
	@Autowired
	CricketStaffService service;

	@PostMapping("/insertstaff")
	public String insertCricketStaff(@RequestBody CricketStaff staff)
	{
		return service.insertCricketStaff(staff);
	}


//	  @GetMapping("/allstaff") 
//	  public List<CricketStaff> getAllStaff()
//	  {
//		  return service.getAllStaff();
}
