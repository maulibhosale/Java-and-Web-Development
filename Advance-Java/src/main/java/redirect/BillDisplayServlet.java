package redirect;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/BillDisplayServlet")
public class BillDisplayServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = (String) request.getAttribute("name");

        int units = (Integer) request.getAttribute("units");

        int total = (Integer) request.getAttribute("total");

        out.println("<h2>Electricity Bill</h2>");
        out.println("Customer Name: " + name + "<br>");
        out.println("Units Consumed: " + units + "<br>");
        out.println("Total Bill: Rs. " + total);
	}
}
