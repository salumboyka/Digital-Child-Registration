package com.digitalchild.servlet;

import com.digitalchild.model.Bed;
import com.digitalchild.model.Room;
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

@WebServlet(name = "ResidentialAllocationServlet", urlPatterns = { "/residential-allocation" })
public class ResidentialAllocationServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Room> rooms = new ArrayList<>();
        List<Bed> beds = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rsRoom = stmt.executeQuery("SELECT * FROM room")) {
            while (rsRoom.next()) {
                Room room = new Room();
                room.setRoomId(rsRoom.getInt("room_id"));
                room.setRoomNumber(rsRoom.getString("room_number"));
                room.setCapacity(rsRoom.getInt("capacity"));
                room.setGenderCategory(rsRoom.getString("gender_category"));
                rooms.add(room);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rsBed = stmt.executeQuery("SELECT * FROM bed WHERE status='Available'")) {
            while (rsBed.next()) {
                Bed bed = new Bed();
                bed.setBedId(rsBed.getInt("bed_id"));
                bed.setBedNumber(rsBed.getString("bed_number"));
                bed.setStatus(rsBed.getString("status"));
                bed.setRoomId(rsBed.getInt("room_id"));
                beds.add(bed);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("rooms", rooms);
        request.setAttribute("beds", beds);
        request.getRequestDispatcher("/views/residential_allocation.html").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String childId = request.getParameter("childId");
        String roomId = request.getParameter("roomId");
        String bedId = request.getParameter("bedId");
        String startDate = java.time.LocalDate.now().toString();
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO bed_assignment (child_id, bed_id, start_date) VALUES (?, ?, ?)")) {
            stmt.setInt(1, Integer.parseInt(childId));
            stmt.setInt(2, Integer.parseInt(bedId));
            stmt.setString(3, startDate);
            stmt.executeUpdate();
            // Mark bed as occupied
            try (PreparedStatement updateBed = conn
                    .prepareStatement("UPDATE bed SET status='Occupied' WHERE bed_id=?")) {
                updateBed.setInt(1, Integer.parseInt(bedId));
                updateBed.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("/residential-allocation");
    }
}
