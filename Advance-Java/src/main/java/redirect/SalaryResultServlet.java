package redirect;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/SalaryResultServlet")
public class SalaryResultServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = (String) request.getAttribute("name");

        double basic = (Double) request.getAttribute("basic");

        double hra = (Double) request.getAttribute("hra");

        double da = (Double) request.getAttribute("da");

        double gross = (Double) request.getAttribute("gross");

        out.println("<h2>Employee Salary Details</h2>");

        out.println("Employee Name: " + name + "<br>");
        out.println("Basic Salary: " + basic + "<br>");
        out.println("HRA: " + hra + "<br>");
        out.println("DA: " + da + "<br>");
        out.println("Gross Salary: " + gross);
	}


}
