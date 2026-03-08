package com.digitalchild.servlet;

import com.digitalchild.util.DBUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@WebServlet(name = "ResidenceAllocationServlet", urlPatterns = { "/residence-allocation" })
public class ResidenceAllocationServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String childName = request.getParameter("childName");
        String residenceName = request.getParameter("residenceName");
        String roomNumber = request.getParameter("roomNumber");
        String bedNumber = request.getParameter("bedNumber");
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO residence_allocation (child_name, residence_name, room_number, bed_number) VALUES (?, ?, ?, ?)")) {
            stmt.setString(1, childName);
            stmt.setString(2, residenceName);
            stmt.setString(3, roomNumber);
            stmt.setString(4, bedNumber);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("/residence_allocation_form.html");
    }
}
