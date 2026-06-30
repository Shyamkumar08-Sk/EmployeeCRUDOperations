package com.kce.employee.hibernateUtil;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateDBUtil {
	
	private static SessionFactory sessionFactory;
	
	public static SessionFactory getSession() {
		
		if(sessionFactory == null) {
			sessionFactory = new Configuration().configure("hiber.cfg.xml").buildSessionFactory();
		}
		return sessionFactory;
	}

}
