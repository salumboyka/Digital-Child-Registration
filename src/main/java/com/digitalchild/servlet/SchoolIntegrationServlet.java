package com.digitalchild.servlet;

import com.digitalchild.model.School;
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

@WebServlet(name = "SchoolIntegrationServlet", urlPatterns = { "/school-integration" })
public class SchoolIntegrationServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<School> schools = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM school")) {
            while (rs.next()) {
                School school = new School();
                school.setSchoolId(rs.getInt("school_id"));
                school.setSchoolName(rs.getString("school_name"));
                school.setLocation(rs.getString("location"));
                school.setContactPerson(rs.getString("contact_person"));
                school.setPhone(rs.getString("phone"));
                schools.add(school);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("schools", schools);
        request.getRequestDispatcher("/views/school_integration.html").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String childId = request.getParameter("childId");
        String schoolId = request.getParameter("schoolId");
        String gradeLevel = request.getParameter("gradeLevel");
        String attendanceRecord = request.getParameter("attendanceRecord");
        String academicPerformance = request.getParameter("academicPerformance");
        String enrollmentDate = java.time.LocalDate.now().toString();
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO enrollment (child_id, school_id, enrollment_date, grade_level, attendance_record, academic_performance) VALUES (?, ?, ?, ?, ?, ?)")) {
            stmt.setInt(1, Integer.parseInt(childId));
            stmt.setInt(2, Integer.parseInt(schoolId));
            stmt.setString(3, enrollmentDate);
            stmt.setString(4, gradeLevel);
            stmt.setString(5, attendanceRecord);
            stmt.setString(6, academicPerformance);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("/school-integration");
    }
}
