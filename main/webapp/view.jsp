<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.kce.employee.entity.Employee"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>


	<%
	Employee employee = (Employee) request.getAttribute("employee");

	if (employee != null) {
	%>

	<table border="1">

		<tr>
			<th>EmpId</th>
			<th>Name</th>
			<th>Department</th>
			<th>Designation</th>
			<th>Salary</th>
		</tr>

		<tr>
			<td><%=employee.getEmpId()%></td>
			<td><%=employee.getName()%></td>
			<td><%=employee.getDept()%></td>
			<td><%=employee.getDesignation()%></td>
			<td><%=employee.getSalary()%></td>
		</tr>

	</table>

	<%
	} else {
	%>

	<h3>Employee Not Found</h3>

	<%
	}
	%>

</body>
</html>