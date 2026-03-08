package com.digitalchild.servlet;

import com.digitalchild.model.DonorContribution;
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

@WebServlet(name = "DonorContributionTrackingServlet", urlPatterns = { "/donor-contribution-tracking" })
public class DonorContributionTrackingServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<DonorContribution> donorContributions = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM donor_contribution")) {
            while (rs.next()) {
                DonorContribution contrib = new DonorContribution();
                contrib.setId(rs.getInt("id"));
                contrib.setDonorName(rs.getString("donor_name"));
                contrib.setDonorType(rs.getString("donor_type"));
                contrib.setContributionType(rs.getString("contribution_type"));
                contrib.setAmountOrDescription(rs.getString("amount_or_description"));
                contrib.setContributionDate(rs.getString("contribution_date"));
                contrib.setPurpose(rs.getString("purpose"));
                donorContributions.add(contrib);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("donorContributions", donorContributions);
        request.getRequestDispatcher("/views/donor_contribution_tracking.html").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String donorName = request.getParameter("donorName");
        String donorType = request.getParameter("donorType");
        String contributionType = request.getParameter("contributionType");
        String amountOrDescription = request.getParameter("amountOrDescription");
        String contributionDate = request.getParameter("contributionDate");
        String purpose = request.getParameter("purpose");
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO donor_contribution (donor_name, donor_type, contribution_type, amount_or_description, contribution_date, purpose) VALUES (?, ?, ?, ?, ?, ?)")) {
            stmt.setString(1, donorName);
            stmt.setString(2, donorType);
            stmt.setString(3, contributionType);
            stmt.setString(4, amountOrDescription);
            stmt.setString(5, contributionDate);
            stmt.setString(6, purpose);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("/donor-contribution-tracking");
    }
}
