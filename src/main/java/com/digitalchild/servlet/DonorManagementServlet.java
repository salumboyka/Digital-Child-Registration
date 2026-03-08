package com.digitalchild.servlet;

import com.digitalchild.model.Donor;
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

@WebServlet(name = "DonorManagementServlet", urlPatterns = { "/donor-management" })
public class DonorManagementServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Donor> donors = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM donor")) {
            while (rs.next()) {
                Donor donor = new Donor();
                donor.setDonorId(rs.getInt("donor_id"));
                donor.setDonorName(rs.getString("donor_name"));
                donor.setDonorType(rs.getString("donor_type"));
                donor.setPhone(rs.getString("phone"));
                donor.setEmail(rs.getString("email"));
                donor.setAddress(rs.getString("address"));
                donors.add(donor);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("donors", donors);
        request.getRequestDispatcher("/views/donor_management.html").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String donorName = request.getParameter("donorName");
        String donorType = request.getParameter("donorType");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String address = request.getParameter("address");
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO donor (donor_name, donor_type, phone, email, address) VALUES (?, ?, ?, ?, ?)")) {
            stmt.setString(1, donorName);
            stmt.setString(2, donorType);
            stmt.setString(3, phone);
            stmt.setString(4, email);
            stmt.setString(5, address);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("/donor-management");
    }
}
