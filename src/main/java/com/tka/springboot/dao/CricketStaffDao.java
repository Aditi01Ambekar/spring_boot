package com.tka.springboot.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.springboot.entity.CricketStaff;

@Repository
public class CricketStaffDao {

	@Autowired
	SessionFactory factory;

	public String insertCricketStaff(CricketStaff staff) throws HibernateException {
		{
			Session session = factory.openSession();
			try
			{
				session.save(staff);
				Transaction tx = session.beginTransaction();
				tx.commit();
				return "CricketStaff Added";
			}catch (Exception e)
			{
				e.printStackTrace();
				return "Failed to added CricketStaff" + e.getMessage();
			}
			finally
			{
				session.close();
			}
			}
			
//			 public List<CricketStaff> getAllCricketStaff()
//			 { 
//				 Session session =factory.openSession();
//				try {
//					 Criteria criteria =session.createCriteria(CricketStaff.class); 
//					 List<CricketStaff> clist;
//					clist = Criteria.list();
//				} catch (HibernateException e) {
//					
//					e.printStackTrace();
//				}
//				 return clist; }
//			 
		}
		
}

