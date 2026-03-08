package com.digitalchild.servlet;

import com.digitalchild.model.GuardianStaffInfo;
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

@WebServlet(name = "GuardianStaffInfoServlet", urlPatterns = { "/guardian-staff-info" })
public class GuardianStaffInfoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<GuardianStaffInfo> guardianStaffInfos = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM guardian_staff_info")) {
            while (rs.next()) {
                GuardianStaffInfo info = new GuardianStaffInfo();
                info.setId(rs.getInt("id"));
                info.setChildName(rs.getString("child_name"));
                info.setGuardianName(rs.getString("guardian_name"));
                info.setRelationship(rs.getString("relationship"));
                info.setStaffName(rs.getString("staff_name"));
                info.setRole(rs.getString("role"));
                guardianStaffInfos.add(info);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("guardianStaffInfos", guardianStaffInfos);
        request.getRequestDispatcher("/views/guardian_staff_info.html").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String childName = request.getParameter("childName");
        String guardianName = request.getParameter("guardianName");
        String relationship = request.getParameter("relationship");
        String staffName = request.getParameter("staffName");
        String role = request.getParameter("role");
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO guardian_staff_info (child_name, guardian_name, relationship, staff_name, role) VALUES (?, ?, ?, ?, ?)")) {
            stmt.setString(1, childName);
            stmt.setString(2, guardianName);
            stmt.setString(3, relationship);
            stmt.setString(4, staffName);
            stmt.setString(5, role);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("/guardian-staff-info");
    }
}
