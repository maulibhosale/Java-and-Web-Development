package Demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/DynamicPage")
public class DynamicPage extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		String name=request.getParameter("username");
		String add=request.getParameter("useradd");
		String email=request.getParameter("useremail");
		String gender=request.getParameter("usergender");
		
		out.print("Name is - " +name+ "<br>");
		out.print("Address is - " +add+ "<br>");
		out.print("Email is - " +email+ "<br>");
		out.print("Gender is - " +gender+ "<br>");
		
	}

}
