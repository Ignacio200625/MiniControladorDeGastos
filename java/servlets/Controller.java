package servlets;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;

@WebServlet("/controller") // ¡con barra inicial!
public class Controller extends HttpServlet {

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // prueba mínima: confirma que el mapping funciona
        resp.setContentType("text/plain;charset=UTF-8");
        resp.getWriter().println("OK GET " + req.getRequestURI());
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // PRG: redirige SIEMPRE con contextPath
        resp.sendRedirect(req.getContextPath() + "/controller");
    }
}
