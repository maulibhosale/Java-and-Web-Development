package rddemo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/SalaryServlet")
public class SalaryServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
	    response.setContentType("text/html");
	   
        double basic = Double.parseDouble(request.getParameter("basic"));

        double hra = basic * 20 / 100;
        double da = basic * 10 / 100;

        double gross = basic + hra + da;

        out.println("HRA = " + hra + "<br>");
        out.println("DA = " + da + "<br>");
        out.println("Gross Salary = " + gross);
	}

	

}
