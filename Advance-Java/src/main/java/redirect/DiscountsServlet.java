package redirect;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;


@WebServlet("/DiscountsServlet")
public class DiscountsServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		 String name = request.getParameter("name");

	        double amount = Double.parseDouble(request.getParameter("amount"));

	        HttpSession sess = request.getSession();

	        sess.setAttribute("name", name);
	        sess.setAttribute("amount", amount);

	        if (amount > 5000) {
	            response.sendRedirect("PremiumCustomerServlet");
	        }
	        else {
	            response.sendRedirect("RegularCustomerServlet");
	        }
	}

	

}
