package com.digitalchild.servlet;

import com.digitalchild.model.PreRegistration;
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

@WebServlet(name = "GuardianPreRegistrationServlet", urlPatterns = { "/guardian-pre-registration" })
public class GuardianPreRegistrationServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<PreRegistration> preRegistrations = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM pre_registration")) {
            while (rs.next()) {
                PreRegistration pr = new PreRegistration();
                pr.setId(rs.getInt("id"));
                pr.setGuardianName(rs.getString("guardian_name"));
                pr.setRelationship(rs.getString("relationship"));
                pr.setPhone(rs.getString("phone"));
                pr.setEmail(rs.getString("email"));
                pr.setChildName(rs.getString("child_name"));
                pr.setDateOfBirth(rs.getString("date_of_birth"));
                preRegistrations.add(pr);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("preRegistrations", preRegistrations);
        request.getRequestDispatcher("/views/guardian_pre_registration.html").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String guardianName = request.getParameter("guardianName");
        String relationship = request.getParameter("relationship");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String childName = request.getParameter("childName");
        String dateOfBirth = request.getParameter("dateOfBirth");
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO pre_registration (guardian_name, relationship, phone, email, child_name, date_of_birth) VALUES (?, ?, ?, ?, ?, ?)")) {
            stmt.setString(1, guardianName);
            stmt.setString(2, relationship);
            stmt.setString(3, phone);
            stmt.setString(4, email);
            stmt.setString(5, childName);
            stmt.setString(6, dateOfBirth);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("/guardian-pre-registration");
    }
}
