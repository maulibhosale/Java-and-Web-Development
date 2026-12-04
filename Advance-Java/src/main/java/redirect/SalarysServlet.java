package redirect;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;


@WebServlet("/SalarysServlet")
public class SalarysServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("name");
        double basic = Double.parseDouble(request.getParameter("basic"));
        
        double hra = basic * 20 / 100;

        double da = basic * 10 / 100;

        double gross = basic + hra + da;

        request.setAttribute("name", name);
        request.setAttribute("basic", basic);
        request.setAttribute("hra", hra);
        request.setAttribute("da", da);
        request.setAttribute("gross", gross);

        RequestDispatcher rd =
        request.getRequestDispatcher("SalaryResultServlet");

        rd.forward(request, response);
	}

}
