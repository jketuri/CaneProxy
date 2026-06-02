
import FI.realitymodeler.*;
import FI.realitymodeler.common.*;
import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class TestServlet extends HttpServlet
{

public void service(HttpServletRequest req, HttpServletResponse res) throws IOException
{
	ServletOutputStream out = res.getOutputStream();
	out.println("<html><head><title>TestServlet</title></head><body></body>");
	try
	{
		Thread.sleep(30000L);
	}
	catch (InterruptedException ex) {}
}

}
