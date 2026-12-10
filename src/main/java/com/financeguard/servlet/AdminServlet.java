package com.financeguard.servlet;
import jakarta.servlet.*; import jakarta.servlet.http.*; import java.io.IOException;
public class AdminServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        if (req.getSession().getAttribute("userId") == null) { res.sendRedirect("index.jsp"); return; }
        req.getRequestDispatcher("admin.jsp").forward(req, res);
    }
}
