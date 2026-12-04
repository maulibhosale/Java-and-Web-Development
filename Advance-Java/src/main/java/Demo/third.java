package Demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/third")
public class third extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		String text=request.getParameter("type");
		
		if (text.equals("Gold")) {
			out.print("Congratulations as you have Gold Membership you get 20% discount");
		}
		else if (text.equals("Silver")) {
			out.print("Congratulations as you have Silver Membership you get 10% discount");
		}
		else if (text.equals("Bronze")) {
			out.print("Congratulations as you have Bronze Membership you get 5% discount");
		}
		else {
			out.print("Non-members get no discount");
		}
	}

	

}
