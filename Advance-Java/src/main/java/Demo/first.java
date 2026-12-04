package Demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/first")
public class first extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		String n=request.getParameter("num");
		
		int num=Integer.parseInt(n);
		
		if (num<0) {
			out.print(num+ " is negative");
		}
		else if (num>0) {
			out.print(num+ " is positive");
		}
		else {
			out.print(num+ " is zero");
		}
	}


}
