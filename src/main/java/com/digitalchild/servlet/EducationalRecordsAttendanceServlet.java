package com.digitalchild.servlet;

import com.digitalchild.model.EducationalRecord;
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

@WebServlet(name = "EducationalRecordsAttendanceServlet", urlPatterns = { "/educational-records-attendance" })
public class EducationalRecordsAttendanceServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<EducationalRecord> educationalRecords = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM educational_records")) {
            while (rs.next()) {
                EducationalRecord eduRec = new EducationalRecord();
                eduRec.setId(rs.getInt("id"));
                eduRec.setChildName(rs.getString("child_name"));
                eduRec.setSchoolName(rs.getString("school_name"));
                eduRec.setGradeLevel(rs.getString("grade_level"));
                eduRec.setAttendanceRecord(rs.getString("attendance_record"));
                eduRec.setAcademicPerformance(rs.getString("academic_performance"));
                educationalRecords.add(eduRec);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("educationalRecords", educationalRecords);
        request.getRequestDispatcher("/views/educational_records_attendance.html").forward(request, response);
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
                        "INSERT INTO educational_records (child_name, school_name, grade_level, attendance_record, academic_performance) VALUES (?, ?, ?, ?, ?)")) {
            stmt.setString(1, childName);
            stmt.setString(2, schoolName);
            stmt.setString(3, gradeLevel);
            stmt.setString(4, attendanceRecord);
            stmt.setString(5, academicPerformance);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("/educational-records-attendance");
    }
}
