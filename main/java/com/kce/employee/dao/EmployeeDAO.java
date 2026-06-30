package com.kce.employee.dao;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.kce.employee.entity.Employee;
import com.kce.employee.hibernateUtil.HibernateDBUtil;

public class EmployeeDAO {
	
	private static SessionFactory sessionFactory;
	private static Session session;
	
	public String insert(Employee employee) {
		
		sessionFactory = HibernateDBUtil.getSession();
		session = sessionFactory.openSession();		
		session.getTransaction().begin();
		
		session.persist(employee);
		session.getTransaction().commit();
		
		session.close();
		
		return "Added";
	}
	public String update(Employee employee) {
		
		sessionFactory = HibernateDBUtil.getSession();
		session = sessionFactory.openSession();
		session.getTransaction().begin();
		
		Employee _employee = session.get(Employee.class, employee.getEmpId());
		
		if(_employee == null) {
			session.close();
			return "Employee not found !!!";
		}

		
		_employee.setName(employee.getName());
		_employee.setDept(employee.getDept());
		_employee.setDesignation(employee.getDesignation());
		_employee.setSalary(employee.getSalary());
	    
		session.getTransaction().commit();
		
		session.close();
		
		return "Updated";
	}
	public String delete(int empId) {
		
		sessionFactory = HibernateDBUtil.getSession();
		session = sessionFactory.openSession();
		
		session.getTransaction().begin();
		
		Employee _employee = session.get(Employee.class, empId);
		
		if(_employee == null) {
			session.close();
			return "No Matching Records";
		}
		
		session.remove(_employee);
		session.getTransaction().commit();
		
		session.close();
		
		return "Deleted";
	}

	public Employee fetch(int empId) {
		
		sessionFactory = HibernateDBUtil.getSession();
		session = sessionFactory.openSession();
		
		Employee employee = session.get(Employee.class, empId);
		
		session.close();
		
		return employee;
		
	}
	public ArrayList<Employee> fetchAll(){
		
		sessionFactory = HibernateDBUtil.getSession();
		session = sessionFactory.openSession();
		
		ArrayList<Employee> list = new ArrayList<>(session.createQuery("from Employee",Employee.class).list());
		
		session.close();
		
		return list;
	}
}



