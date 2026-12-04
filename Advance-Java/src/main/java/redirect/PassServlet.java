package redirect;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/PassServlet")
public class PassServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = (String) request.getAttribute("name");
        int total = (Integer) request.getAttribute("total");
        double percentage = (Double) request.getAttribute("percentage");

        out.println("<h2>Student Passed!</h2>");
        out.println("Student Name: " + name + "<br>");
        out.println("Total Marks: " + total + "<br>");
        out.println("Percentage: " + percentage + "%");
	}

}
