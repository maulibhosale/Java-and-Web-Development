package rddemo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/AnnualServlet")
public class AnnualServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
	    response.setContentType("text/html");
	    
	    double salary = Double.parseDouble(request.getParameter("salary"));

        double annual = salary * 12;
        double bonus = annual * 10 / 100;

        double total = annual + bonus;

        out.println("Annual Salary = " + annual + "<br>");
        out.println("Bonus = " + bonus + "<br>");
        out.println("Total Annual Income = " + total);
	}

	

}
