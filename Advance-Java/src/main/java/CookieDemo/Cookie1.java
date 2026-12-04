package CookieDemo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Cookie;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/Cookie1")
public class Cookie1 extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		response.setContentType("text/html");
		
		Cookie ck1=new Cookie("name", "Ram");
		Cookie ck2=new Cookie("add", "Pune");
		
		response.addCookie(ck1);
		response.addCookie(ck2);
		
		out.print("<a href='Cookie2'> Click to see cookies</a>");
	}

}
