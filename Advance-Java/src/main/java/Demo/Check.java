package Demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/Check")
public class Check extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");

		String n=request.getParameter("num");
		
		int num=Integer.parseInt(n);
		
		if (num<50) {
			out.print("Product is Cheap");
		}
		else if (num>50 && num<200) {
			out.print("Product is Affordable");
		}
		else {
			out.print("Product is Expensive");
		}
	}

	

}
