package Demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/Demo2")
public class Demo2 extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		String name="MindScripts";
		out.print(name.length());
		out.print("<br>");
		out.print(name.toLowerCase());
		
		int a=45;
		int b=17;
		int c=a+b;
		out.print("<br>");
		out.print("Addition is "+c);
	}

}
