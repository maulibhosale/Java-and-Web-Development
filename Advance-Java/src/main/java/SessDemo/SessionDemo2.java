package SessDemo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.Date;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/SessionDemo2")
public class SessionDemo2 extends HttpServlet {
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		response.setContentType("text/html");
		
		HttpSession sess=request.getSession();
		out.print(sess.getAttribute("age") +"<br>");
		out.print("S2 : " +sess.getId()+ "<br>");
		
		out.print(sess.getMaxInactiveInterval());    //seconds
		sess.setMaxInactiveInterval(10);
		long l = sess.getCreationTime();
		Date d = new Date(l);
		out.print("<br>"+d);
	}

}
