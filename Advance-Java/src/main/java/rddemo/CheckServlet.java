package rddemo;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/CheckServlet")
public class CheckServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		String name=request.getParameter("username");
		
		RequestDispatcher rd;
		if(name == null || name.trim().isEmpty()) {
			rd=request.getRequestDispatcher("ErrorServlet");
			rd.forward(request, response);
		}
		
		else {
			rd=request.getRequestDispatcher("SuccessServlet");
			rd.forward(request, response);
		}
	}

	

}
