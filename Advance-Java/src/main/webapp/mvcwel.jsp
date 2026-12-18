<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

Welcome,<%= session.getAttribute("username") %> <br>

<%@page import="mvcdemo.*" %>
<%User u1=(User)session.getAttribute("user"); %>
Hello,<%=u1.getName() %>

</body>
</html>