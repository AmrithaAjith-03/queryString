package queryString;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/product")
public class prdct extends HttpServlet
{
	public void service(HttpServletRequest req,HttpServletResponse res) throws IOException 
	{
		int squ=Integer.parseInt(req.getParameter("total"));
		
		PrintWriter wr=res.getWriter();
		wr.print("square value " +(squ*squ));
		
	}
}
