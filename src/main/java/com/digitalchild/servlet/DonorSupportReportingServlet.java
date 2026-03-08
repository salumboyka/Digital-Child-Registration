package com.digitalchild.servlet;

import com.digitalchild.model.DonorSupport;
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

@WebServlet(name = "DonorSupportReportingServlet", urlPatterns = { "/donor-support-reporting" })
public class DonorSupportReportingServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<DonorSupport> donorSupports = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM donor_support")) {
            while (rs.next()) {
                DonorSupport support = new DonorSupport();
                support.setId(rs.getInt("id"));
                support.setDonorName(rs.getString("donor_name"));
                support.setSupportedFacility(rs.getString("supported_facility"));
                support.setContributionType(rs.getString("contribution_type"));
                support.setAmountOrDescription(rs.getString("amount_or_description"));
                support.setContributionDate(rs.getString("contribution_date"));
                donorSupports.add(support);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("donorSupports", donorSupports);
        request.getRequestDispatcher("/views/donor_support_reporting.html").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String donorName = request.getParameter("donorName");
        String supportedFacility = request.getParameter("supportedFacility");
        String contributionType = request.getParameter("contributionType");
        String amountOrDescription = request.getParameter("amountOrDescription");
        String contributionDate = request.getParameter("contributionDate");
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO donor_support (donor_name, supported_facility, contribution_type, amount_or_description, contribution_date) VALUES (?, ?, ?, ?, ?)")) {
            stmt.setString(1, donorName);
            stmt.setString(2, supportedFacility);
            stmt.setString(3, contributionType);
            stmt.setString(4, amountOrDescription);
            stmt.setString(5, contributionDate);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("/donor-support-reporting");
    }
}
