package com.digitalchild.servlet;

import com.digitalchild.model.SchoolIntegration;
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

@WebServlet(name = "SchoolIntegrationTrackingServlet", urlPatterns = { "/school-integration-tracking" })
public class SchoolIntegrationTrackingServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<SchoolIntegration> schoolIntegrations = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM school_integration")) {
            while (rs.next()) {
                SchoolIntegration schoolRec = new SchoolIntegration();
                schoolRec.setId(rs.getInt("id"));
                schoolRec.setChildName(rs.getString("child_name"));
                schoolRec.setSchoolName(rs.getString("school_name"));
                schoolRec.setGradeLevel(rs.getString("grade_level"));
                schoolRec.setAttendanceRecord(rs.getString("attendance_record"));
                schoolRec.setAcademicPerformance(rs.getString("academic_performance"));
                schoolIntegrations.add(schoolRec);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("schoolIntegrations", schoolIntegrations);
        request.getRequestDispatcher("/views/school_integration_tracking.html").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String childName = request.getParameter("childName");
        String schoolName = request.getParameter("schoolName");
        String gradeLevel = request.getParameter("gradeLevel");
        String attendanceRecord = request.getParameter("attendanceRecord");
        String academicPerformance = request.getParameter("academicPerformance");
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO school_integration (child_name, school_name, grade_level, attendance_record, academic_performance) VALUES (?, ?, ?, ?, ?)")) {
            stmt.setString(1, childName);
            stmt.setString(2, schoolName);
            stmt.setString(3, gradeLevel);
            stmt.setString(4, attendanceRecord);
            stmt.setString(5, academicPerformance);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("/school-integration-tracking");
    }
}
