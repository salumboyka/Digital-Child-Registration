package com.digitalchild.servlet;

import com.digitalchild.util.DBUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;

@WebServlet(name = "ReportsServlet", urlPatterns = { "/reports" })
public class ReportsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Example: Child count report
        int childCount = 0;
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS count FROM child")) {
            if (rs.next()) {
                childCount = rs.getInt("count");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("childCount", childCount);
        request.getRequestDispatcher("/views/reports.html").forward(request, response);
    }
}
