package com.financeguard.servlet;
import com.financeguard.model.Expense;
import com.financeguard.util.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.*;

@WebServlet("/expenses")
public class ExpenseServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("userId") == null) { res.sendRedirect("index.jsp"); return; }
        int uid = (int) s.getAttribute("userId");
        try (Connection c = DBConnection.getConnection()) {
            if ("delete".equals(req.getParameter("action"))) {
                try (PreparedStatement d = c.prepareStatement("DELETE FROM expenses WHERE id=? AND user_id=?")) {
                    d.setInt(1, Integer.parseInt(req.getParameter("id"))); d.setInt(2, uid); d.executeUpdate();
                }
                res.sendRedirect("expenses"); return;
            }
            List<Expense> list = new ArrayList<>();
            double total = 0;
            try (PreparedStatement ps = c.prepareStatement("SELECT * FROM expenses WHERE user_id=? ORDER BY date DESC")) {
                ps.setInt(1, uid);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    double amt = rs.getDouble("amount"); total += amt;
                    list.add(new Expense(rs.getInt("id"), rs.getString("title"), rs.getString("category"), amt, rs.getString("date")));
                }
            }
            req.setAttribute("expenses", list);
            req.setAttribute("totalOutflow", total);
            req.getRequestDispatcher("dashboard.jsp").forward(req, res);
        } catch (Exception e) { throw new ServletException(e); }
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("userId") == null) { res.sendRedirect("index.jsp"); return; }
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("INSERT INTO expenses(user_id, title, category, amount, date) VALUES(?,?,?,?,?)")) {
            ps.setInt(1, (int) s.getAttribute("userId"));
            ps.setString(2, req.getParameter("title"));
            ps.setString(3, req.getParameter("category"));
            ps.setDouble(4, Double.parseDouble(req.getParameter("amount")));
            ps.setString(5, req.getParameter("date"));
            ps.executeUpdate();
            res.sendRedirect("expenses");
        } catch (Exception e) { throw new ServletException(e); }
    }
}
