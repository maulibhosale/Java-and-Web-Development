package redirect;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;


@WebServlet("/ElectricitysServlet")
public class ElectricitysServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("name");

        int units = Integer.parseInt(request.getParameter("units"));

        int bill = units * 8;

        int total = bill + 100;

        request.setAttribute("name", name);
        request.setAttribute("units", units);
        request.setAttribute("total", total);

        RequestDispatcher rd =
        request.getRequestDispatcher("BillDisplayServlet");

        rd.forward(request, response);
	}

}
