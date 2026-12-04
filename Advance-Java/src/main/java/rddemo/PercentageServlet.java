package rddemo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/PercentageServlet")
public class PercentageServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
	    response.setContentType("text/html");
	    
	    int a = Integer.parseInt(request.getParameter("a"));
        int b = Integer.parseInt(request.getParameter("b"));
        int c = Integer.parseInt(request.getParameter("c"));
        int d = Integer.parseInt(request.getParameter("d"));
        int e = Integer.parseInt(request.getParameter("e"));

        int total = a + b + c + d + e;

        double per = (total / 500.0) * 100;

        out.println("Total Marks = " + total + "<br>");
        out.println("Percentage = " + per + "%");
	}

	

}
