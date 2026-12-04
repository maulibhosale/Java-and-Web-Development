<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<% String name = request.getParameter("username"); %>
<% String pass = request.getParameter("userpass"); %>
<%--    <p>My Name is <%= name --%></p>
        <p>My Password is <%= pass %></p>    --%>
<% if(name.equals("admin") && pass.equals("123")) {
	response.sendRedirect("welcome.jsp");
} else {
	response.sendRedirect("error.jsp");
}
%>
</body>
</html>