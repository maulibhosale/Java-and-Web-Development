<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%= "My name is Mauli" %> <Br>   <!-- expression tag -->
<% int age = 35; %>
<%= "Age is " +age %>

<%! int cube(int n) {       /*declaration tag*/
	return n*n*n;
}%>

<br>

<%= cube(5) %> <br>
<%! String tech="Java Server Pages" ;%>
<%= tech %>

</body>
</html>