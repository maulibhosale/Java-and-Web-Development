<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.Date"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%=session.getId() %> <br>
<%=new Date(session.getCreationTime()) %> <br>
<%= session.getMaxInactiveInterval() %> <br>
<%session.setMaxInactiveInterval(10); %>

<%session.setAttribute("user", "Mauli"); %>
<a href=sessdemo2.jsp>click to see value of session</a>
</body>
</html>