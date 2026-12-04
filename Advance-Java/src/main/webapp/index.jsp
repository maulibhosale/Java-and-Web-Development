<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
Hello world <br>
<% out.print("I am scriplet tag"); %>   <!-- scripplet tag -->
<% String name = "Mauli"; %>
My name is: <% out.println(name); %>
<br>
<% int num = 45;
if(num%2==0) {
	out.print("Number is Even");
}
else {
	out.print("Number is odd");
}

%>
</body>
</html>