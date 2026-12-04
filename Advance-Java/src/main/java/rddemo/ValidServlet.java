package rddemo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.RequestDispatcher;

@WebServlet("/ValidServlet")
public class ValidServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		String name=request.getParameter("username");
		String pass=request.getParameter("userpass");
		RequestDispatcher rd;
		if(pass.equals("admin")) {
			rd=request.getRequestDispatcher("HomeServlet");
			rd.forward(request, response);
		}
		
		else {
			out.print("<h2> Password is incorrect... try login again </h2>");
			rd=request.getRequestDispatcher("login.html");
			rd.include(request, response);
		}
		
	}

}
