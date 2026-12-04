package redirect;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/RegularCustomerServlet")
public class RegularCustomerServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession sess = request.getSession();

        String name = (String) sess.getAttribute("name");

        out.println("<h2>Welcome " + name + "</h2>");
        out.println("<h3>You are a Regular Customer!</h3>");
        out.println("<h3>You get a regular discount.</h3>");
	}	

}
