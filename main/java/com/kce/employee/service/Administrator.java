package com.kce.employee.service;

import java.util.ArrayList;

import com.kce.employee.dao.EmployeeDAO;
import com.kce.employee.entity.Employee;

public class Administrator {
	
	EmployeeDAO employeeDAO = new EmployeeDAO();
	
	public String insert(Employee employee) {
		
		if(employee == null) {
			return "Employee details cannot be Empty !!!";
		}
		
		return employeeDAO.insert(employee);
	}
	public String update(Employee employee) {
		
		if(employee == null) {
			return "Employee details cannot be Empty !!!";
		}
		return employeeDAO.update(employee);
	}
	public String delete(int empId) {
		
		if(empId <= 0) {
			return "Invalid EmpID";
		}
		
		return employeeDAO.delete(empId);
	}
	public Employee fetch(int empId) {
		
		if(empId <= 0) {
			return null;
		}
		
		return employeeDAO.fetch(empId);
		
	}
	public ArrayList<Employee> fetchAll(){
		
		return employeeDAO.fetchAll();
		
	}

}







