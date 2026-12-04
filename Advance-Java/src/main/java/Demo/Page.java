package Demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/Page")
public class Page extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		String name=request.getParameter("username");
		String age=request.getParameter("userage");
		String add=request.getParameter("useradd");
		String email=request.getParameter("useremail");
		String contact=request.getParameter("usercontact");
		String domain=request.getParameter("userdomain");
		String dob=request.getParameter("userdob");
		String gy=request.getParameter("useryear");
		
		out.print("Name is - " +name+ "<br>");
		out.print("Age is - " +age+ "<br>");
		out.print("Address is - " +add+ "<br>");
		out.print("Email is - " +email+ "<br>");
		out.print("Contact is - " +contact+ "<br>");
		out.print("Domain is - " +domain+ "<br>");
		out.print("Date of birth is - " +dob+ "<br>");
		out.print("Graduation year is - " +gy+ "<br>");
		
	}

	
}
