package rddemo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/ProfitServlet")
public class ProfitServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		PrintWriter out = response.getWriter();
	    response.setContentType("text/html");
		
	    int cp = Integer.parseInt(request.getParameter("cp"));
        int sp = Integer.parseInt(request.getParameter("sp"));

        if (sp > cp) {
            out.println("Profit = " + (sp - cp));
        }
        else if (cp > sp) {
            out.println("Loss = " + (cp - sp));
        }
        else {
            out.println("No Profit No Loss");
        }
		 
	 
	}

	

}
