package com.digitalchild.servlet;

import com.digitalchild.model.Child;
import com.digitalchild.util.DBUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "ChildProfileServlet", urlPatterns = { "/child-profile" })
public class ChildProfileServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Child> children = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM child")) {
            while (rs.next()) {
                Child child = new Child();
                child.setChildId(rs.getInt("child_id"));
                child.setFirstName(rs.getString("first_name"));
                child.setLastName(rs.getString("last_name"));
                child.setDateOfBirth(rs.getString("date_of_birth"));
                child.setGender(rs.getString("gender"));
                child.setAdmissionDate(rs.getString("admission_date"));
                child.setHealthStatus(rs.getString("health_status"));
                child.setCurrentStatus(rs.getString("current_status"));
                children.add(child);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("children", children);
        request.getRequestDispatcher("/views/child_profile.html").forward(request, response);
    }
}
