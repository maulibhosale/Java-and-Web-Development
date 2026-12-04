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

<% if(name.equals("admin") && pass.equals("123")) {
	RequestDispatcher rd =
    request.getRequestDispatcher("welcome.jsp");
    rd.forward(request, response);
} else {
    RequestDispatcher rd =
    request.getRequestDispatcher("error.jsp");
    rd.forward(request, response);
}
%>
</body>
</html>