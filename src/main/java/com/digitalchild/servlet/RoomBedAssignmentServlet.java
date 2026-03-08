package com.digitalchild.servlet;

import com.digitalchild.model.RoomBedAssignment;
import com.digitalchild.util.DBUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "RoomBedAssignmentServlet", urlPatterns = { "/room-bed-assignment" })
public class RoomBedAssignmentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<RoomBedAssignment> roomBedAssignments = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM room_bed_assignment")) {
            while (rs.next()) {
                RoomBedAssignment assignment = new RoomBedAssignment();
                assignment.setId(rs.getInt("id"));
                assignment.setChildName(rs.getString("child_name"));
                assignment.setRoomNumber(rs.getString("room_number"));
                assignment.setBedNumber(rs.getString("bed_number"));
                assignment.setAssignmentDate(rs.getString("assignment_date"));
                roomBedAssignments.add(assignment);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("roomBedAssignments", roomBedAssignments);
        request.getRequestDispatcher("/views/room_bed_assignment.html").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String childName = request.getParameter("childName");
        String roomNumber = request.getParameter("roomNumber");
        String bedNumber = request.getParameter("bedNumber");
        String assignmentDate = LocalDate.now().toString();
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO room_bed_assignment (child_name, room_number, bed_number, assignment_date) VALUES (?, ?, ?, ?)")) {
            stmt.setString(1, childName);
            stmt.setString(2, roomNumber);
            stmt.setString(3, bedNumber);
            stmt.setString(4, assignmentDate);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("/room-bed-assignment");
    }
}
