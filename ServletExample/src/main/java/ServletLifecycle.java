import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class ServletLifecycle extends HttpServlet {
    @Override
    public void init() throws ServletException {
        System.out.println("Server Initialized");
    }

    @Override
    public void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Service method called");
        resp.setContentType("text/html");
        PrintWriter pw= resp.getWriter();
        pw.println("<h2>Welcome to the server</h2>");
    }

    @Override
    public void destroy(){

    }
}
