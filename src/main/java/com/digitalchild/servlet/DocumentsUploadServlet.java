package com.digitalchild.servlet;

import com.digitalchild.model.DocumentUpload;
import com.digitalchild.util.DBUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;
import java.nio.file.Paths;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "DocumentsUploadServlet", urlPatterns = { "/documents-upload" })
@MultipartConfig
public class DocumentsUploadServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<DocumentUpload> documents = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM documents_upload")) {
            while (rs.next()) {
                DocumentUpload doc = new DocumentUpload();
                doc.setId(rs.getInt("id"));
                doc.setChildName(rs.getString("child_name"));
                doc.setDocType(rs.getString("doc_type"));
                doc.setFileName(rs.getString("file_name"));
                doc.setUploadDate(rs.getString("upload_date"));
                documents.add(doc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.setAttribute("documents", documents);
        request.getRequestDispatcher("/views/documents_upload.html").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String childName = request.getParameter("childName");
        String docType = request.getParameter("docType");
        Part filePart = request.getPart("document");
        String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
        String uploadDate = LocalDate.now().toString();
        // Save file to disk (optional, here just store filename)
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO documents_upload (child_name, doc_type, file_name, upload_date) VALUES (?, ?, ?, ?)")) {
            stmt.setString(1, childName);
            stmt.setString(2, docType);
            stmt.setString(3, fileName);
            stmt.setString(4, uploadDate);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("/documents-upload");
    }
}
