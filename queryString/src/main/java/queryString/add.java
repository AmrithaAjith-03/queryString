package queryString;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/find")
public class add extends HttpServlet
{
	public void service(HttpServletRequest req,HttpServletResponse res) throws IOException
	{
		int a=Integer.parseInt(req.getParameter("us1"));
		int b=Integer.parseInt(req.getParameter("us2"));
		
		int sum=a+b;
		
		res.sendRedirect("product?total="+sum); //queryString
	}
}
