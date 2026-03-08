package com.digitalchild.servlet;

import com.digitalchild.model.Admission;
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

@WebServlet(name = "ChildAdmissionServlet", urlPatterns = { "/child-admission" })
public class ChildAdmissionServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Admission> admittedChildren = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM admission")) {
            while (rs.next()) {
                Admission adm = new Admission();
                adm.setId(rs.getInt("id"));
                adm.setChildName(rs.getString("child_name"));
                adm.setDateOfBirth(rs.getString("date_of_birth"));
                adm.setGender(rs.getString("gender"));
                adm.setAdmissionDate(rs.getString("admission_date"));
                adm.setHealthStatus(rs.getString("health_status"));
                admittedChildren.add(adm);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("admittedChildren", admittedChildren);
        request.getRequestDispatcher("/views/child_admission.html").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String childName = request.getParameter("childName");
        String dateOfBirth = request.getParameter("dateOfBirth");
        String gender = request.getParameter("gender");
        String admissionDate = request.getParameter("admissionDate");
        String healthStatus = request.getParameter("healthStatus");
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO admission (child_name, date_of_birth, gender, admission_date, health_status) VALUES (?, ?, ?, ?, ?)")) {
            stmt.setString(1, childName);
            stmt.setString(2, dateOfBirth);
            stmt.setString(3, gender);
            stmt.setString(4, admissionDate);
            stmt.setString(5, healthStatus);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("/child-admission");
    }
}
