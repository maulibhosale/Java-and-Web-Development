package rddemo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/DiscountServlet")
public class DiscountServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
	    response.setContentType("text/html");
	    
	    double price = Double.parseDouble(request.getParameter("price"));
        double d = Double.parseDouble(request.getParameter("discount"));

        double amount = price * d / 100;
        double finalPrice = price - amount;

        out.println("Discount Amount = " + amount + "<br>");
        out.println("Final Price = " + finalPrice);
	}

	

}
