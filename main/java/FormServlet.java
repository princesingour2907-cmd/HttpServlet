import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class FormServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        out.println("<h2> welcome to CFS</h2");
        out.println("<p> You can contact us 7879270812</p>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name=req.getParameter("name");
        String course=req.getParameter("course");
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        out.println("<h2> Students details</h2");
        out.println("<p> Students name= :"+name+"</p>");
        out.println("<p> Students course= :"+course+"</p>");

    }
}
