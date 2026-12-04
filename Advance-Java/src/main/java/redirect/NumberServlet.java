package redirect;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/NumberServlet")
public class NumberServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int num = Integer.parseInt(request.getParameter("num"));

        if (num > 0) {
            response.sendRedirect("PositiveServlet");
        }
        else if (num < 0) {
            response.sendRedirect("NegativeServlet");
        }
        else {
            response.sendRedirect("ZeroServlet");
        }
	}
}
