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

@WebServlet(name = "ChildRegistrationServlet", urlPatterns = { "/child-registration" })
public class ChildRegistrationServlet extends HttpServlet {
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

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String dateOfBirth = request.getParameter("dateOfBirth");
        String gender = request.getParameter("gender");
        String admissionDate = request.getParameter("admissionDate");
        String healthStatus = request.getParameter("healthStatus");
        String currentStatus = "Active";
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO child (first_name, last_name, date_of_birth, gender, admission_date, health_status, current_status) VALUES (?, ?, ?, ?, ?, ?, ?)")) {
            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setString(3, dateOfBirth);
            stmt.setString(4, gender);
            stmt.setString(5, admissionDate);
            stmt.setString(6, healthStatus);
            stmt.setString(7, currentStatus);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("/child-registration");
    }
}
