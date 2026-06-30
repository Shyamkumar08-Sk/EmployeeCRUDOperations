<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ page import="java.util.ArrayList" %>
<%@ page import="com.kce.employee.entity.Employee" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View All</title>
</head>
<body>
	<%
	ArrayList<Employee> list = (ArrayList<Employee>) request.getAttribute("list");

	if (list != null) {
	%>

	<table border="1">
		<tr>
			<th>EmpId</th>
			<th>Name</th>
			<th>Department</th>
			<th>Designation</th>
			<th>Salary</th>
		</tr>
		<%
		for (Employee employee : list) {
		%>

		<tr>
			<td><%=employee.getEmpId()%></td>
			<td><%=employee.getName()%></td>
			<td><%=employee.getDept()%></td>
			<td><%=employee.getDesignation()%></td>
			<td><%=employee.getSalary()%></td>
		</tr>

		<%
			}
		}
	else{
	%>
		<h2>No Employees Found !!!</h2>
	<%
	}
		%>
	</table>
	


</body>
</html>