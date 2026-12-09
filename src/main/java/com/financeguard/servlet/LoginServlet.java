package com.financeguard.servlet;
import com.financeguard.util.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String email = req.getParameter("email");
        String pass = req.getParameter("password");
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT id, name, password, role, status FROM users WHERE email=?")) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next() && "ACTIVE".equals(rs.getString("status")) && pass.equals(rs.getString("password"))) {
                HttpSession s = req.getSession();
                s.setAttribute("userId", rs.getInt("id"));
                s.setAttribute("userName", rs.getString("name"));
                s.setAttribute("userRole", rs.getString("role"));
                try (PreparedStatement log = c.prepareStatement("INSERT INTO audit_logs(action, user_email) VALUES('User Login', ?)")) {
                    log.setString(1, email); log.executeUpdate();
                }
                res.sendRedirect("expenses");
            } else {
                req.setAttribute("error", "Invalid credentials or blocked account.");
                req.getRequestDispatcher("index.jsp").forward(req, res);
            }
        } catch (Exception e) { throw new ServletException(e); }
    }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        if (req.getSession(false) != null) req.getSession().invalidate();
        res.sendRedirect("index.jsp");
    }
}
