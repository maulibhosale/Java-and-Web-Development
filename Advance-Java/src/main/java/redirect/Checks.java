package redirect;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/Checks")
public class Checks extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		PrintWriter out = response.getWriter();
		
		String name=request.getParameter("username");
		if(name.length()>=8) {
			HttpSession sess=request.getSession();
			sess.setAttribute("user", name);
			
			response.sendRedirect("WelServ");
		}
		else {
			response.sendRedirect("error.html");
		}
		
		
	}

	

}
