package rddemo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/TravelServlet")
public class TravelServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
	    response.setContentType("text/html");
	    
	    double distance = Double.parseDouble(request.getParameter("distance"));
        double mileage = Double.parseDouble(request.getParameter("mileage"));
        double price = Double.parseDouble(request.getParameter("price"));

        double petrol = distance / mileage;
        double expense = petrol * price;

        out.println("Petrol Required = " + petrol + " Litres<br>");
        out.println("Total Expense = Rs. " + expense);
	}

	

}
