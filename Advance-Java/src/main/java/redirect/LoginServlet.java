package redirect;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		String name = request.getParameter("username");
        String pass = request.getParameter("password");

        RequestDispatcher rd;

        if (name.equals("admin") && pass.equals("admin")) {
            rd = request.getRequestDispatcher("WelcomeServlet");
        }
        else {
            rd = request.getRequestDispatcher("ErrorsServlet");
        }

        rd.forward(request, response);
	}	

}
