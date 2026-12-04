package redirect;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;


@WebServlet("/ResultsServlet")
public class ResultsServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("name");

        int java = Integer.parseInt(request.getParameter("java"));
        int sql = Integer.parseInt(request.getParameter("sql"));
        int html = Integer.parseInt(request.getParameter("html"));

        int total = java + sql + html;

        double percentage = (total / 300.0) * 100;

        request.setAttribute("name", name);
        request.setAttribute("total", total);
        request.setAttribute("percentage", percentage);

        RequestDispatcher rd;

        if (percentage >= 40) {
            rd = request.getRequestDispatcher("PassServlet");
        }
        else {
            rd = request.getRequestDispatcher("FailServlet");
        }

        rd.forward(request, response);
	}
}
