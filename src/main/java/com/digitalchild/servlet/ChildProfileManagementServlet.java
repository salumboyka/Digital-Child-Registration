package com.digitalchild.servlet;

import com.digitalchild.model.ChildProfile;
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

@WebServlet(name = "ChildProfileManagementServlet", urlPatterns = { "/child-profile-management" })
public class ChildProfileManagementServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<ChildProfile> childProfiles = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM child_profile")) {
            while (rs.next()) {
                ChildProfile profile = new ChildProfile();
                profile.setId(rs.getInt("id"));
                profile.setChildName(rs.getString("child_name"));
                profile.setDateOfBirth(rs.getString("date_of_birth"));
                profile.setGender(rs.getString("gender"));
                profile.setStatus(rs.getString("status"));
                childProfiles.add(profile);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("childProfiles", childProfiles);
        request.getRequestDispatcher("/views/child_profile_management.html").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String childName = request.getParameter("childName");
        String dateOfBirth = request.getParameter("dateOfBirth");
        String gender = request.getParameter("gender");
        String status = request.getParameter("status");
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO child_profile (child_name, date_of_birth, gender, status) VALUES (?, ?, ?, ?)")) {
            stmt.setString(1, childName);
            stmt.setString(2, dateOfBirth);
            stmt.setString(3, gender);
            stmt.setString(4, status);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("/child-profile-management");
    }
}
