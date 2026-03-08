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

@WebServlet(name = "ChildProfileViewServlet", urlPatterns = { "/child-profile/view" })
public class ChildProfileViewServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String childId = request.getParameter("id");
        Child child = null;
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement("SELECT * FROM child WHERE child_id = ?")) {
            stmt.setString(1, childId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                child = new Child();
                child.setChildId(rs.getInt("child_id"));
                child.setFirstName(rs.getString("first_name"));
                child.setLastName(rs.getString("last_name"));
                child.setDateOfBirth(rs.getString("date_of_birth"));
                child.setGender(rs.getString("gender"));
                child.setCurrentStatus(rs.getString("current_status"));
                child.setHealthStatus(rs.getString("health_status"));
                child.setAdmissionDate(rs.getString("admission_date"));
                child.setGuardianName(rs.getString("guardian_name"));
                child.setResidenceName(rs.getString("residence_name"));
                child.setRoomNumber(rs.getString("room_number"));
                child.setBedNumber(rs.getString("bed_number"));
                child.setSchoolName(rs.getString("school_name"));
                child.setGradeLevel(rs.getString("grade_level"));
                child.setAcademicPerformance(rs.getString("academic_performance"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("child", child);
        request.getRequestDispatcher("/views/child_profile_view.html").forward(request, response);
    }
}
