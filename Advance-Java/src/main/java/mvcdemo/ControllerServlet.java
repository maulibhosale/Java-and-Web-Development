package mvcdemo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/ControllerServlet")
public class ControllerServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		PrintWriter out=response.getWriter();
		String name=request.getParameter("username");
		String pass=request.getParameter("userpass");
		System.out.println(name);
		
		User u = new User();
		u.setName(name);
		u.setPassword(pass);
		//boolean status=u.validate();
		boolean status=Validator.validate(name,pass);
		if(status) {
			HttpSession session=request.getSession();
			session.setAttribute("username", name);
			
			session.setAttribute("user", u);
			response.sendRedirect("mvcwel.jsp");
		}
		else {
			response.sendRedirect("mvcerror.jsp");
		}	
	}
}
