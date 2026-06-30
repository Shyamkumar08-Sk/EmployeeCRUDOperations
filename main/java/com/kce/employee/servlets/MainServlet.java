package com.kce.employee.servlets;

import java.io.IOException;
import java.util.ArrayList;

import com.kce.employee.entity.Employee;
import com.kce.employee.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/main")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String operation = request.getParameter("operation");

		if (operation.equals("insert")) {

			String result = insert(request);

			if (result.equals("Added")) {

				request.setAttribute("result", result);

				RequestDispatcher rd = request.getRequestDispatcher("success.jsp");

				rd.forward(request, response);
			} else {
				request.setAttribute("result", result);

				RequestDispatcher rd = request.getRequestDispatcher("error.jsp");

				rd.forward(request, response);

			}
		} else if (operation.equals("update")) {

			String result = update(request);

			if (result.equals("Updated")) {

				request.setAttribute("result", result);

				RequestDispatcher rd = request.getRequestDispatcher("success.jsp");

				rd.forward(request, response);

			} else {

				request.setAttribute("result", result);

				RequestDispatcher rd = request.getRequestDispatcher("error.jsp");

				rd.forward(request, response);
			}
		} else if (operation.equals("delete")) {

			String result = delete(request);

			if (result.equals("Deleted")) {

				request.setAttribute("result", result);

				RequestDispatcher rd = request.getRequestDispatcher("success.jsp");

				rd.forward(request, response);

			} else {

				request.setAttribute("result", result);

				RequestDispatcher rd = request.getRequestDispatcher("error.jsp");

				rd.forward(request, response);

			}

		} else if (operation.equals("fetch")) {

			Employee employee = fetch(request);

			request.setAttribute("employee", employee);

			RequestDispatcher rd = request.getRequestDispatcher("view.jsp");

			rd.forward(request, response);
		} else if (operation.equals("fetchAll")) {

			ArrayList<Employee> list = fetchAll(request);

			request.setAttribute("list", list);

			RequestDispatcher rd = request.getRequestDispatcher("viewAll.jsp");

			rd.forward(request, response);
		}

	}

	Administrator ad = new Administrator();

	public String insert(HttpServletRequest request) {
		Employee employee = new Employee();

		String name = request.getParameter("name");
		employee.setName(name);

		String dept = request.getParameter("dept");
		employee.setDept(dept);

		String designation = request.getParameter("designation");
		employee.setDesignation(designation);

		double salary = Double.parseDouble(request.getParameter("salary"));
		employee.setSalary(salary);

		return ad.insert(employee);

	}

	public String update(HttpServletRequest request) {

		Employee employee = new Employee();
		
		int empId = Integer.parseInt(request.getParameter("empId"));
		employee.setEmpId(empId);

		String name = request.getParameter("name");
		employee.setName(name);

		String dept = request.getParameter("dept");
		employee.setDept(dept);

		String designation = request.getParameter("designation");
		employee.setDesignation(designation);

		double salary = Double.parseDouble(request.getParameter("salary"));
		employee.setSalary(salary);

		return ad.update(employee);
	}

	public String delete(HttpServletRequest request) {

		int empId = Integer.parseInt(request.getParameter("deleteEmpId"));

		return ad.delete(empId);
	}

	public Employee fetch(HttpServletRequest request) {

		int empId = Integer.parseInt(request.getParameter("fetchEmpId"));

		return ad.fetch(empId);
	}

	public ArrayList<Employee> fetchAll(HttpServletRequest request) {

		return ad.fetchAll();

	}

}
