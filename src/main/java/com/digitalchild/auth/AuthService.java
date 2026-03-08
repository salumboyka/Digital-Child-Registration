package com.digitalchild.auth;

import com.digitalchild.model.User;
import com.digitalchild.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthService {
    public User authenticate(String username, String passwordHash) {
        String sql = "SELECT * FROM user_account WHERE username = ? AND password_hash = ? AND account_status = 'active'";
        try (Connection conn = DBUtil.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, passwordHash);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setPasswordHash(rs.getString("password_hash"));
                user.setRole(rs.getString("role"));
                user.setRelatedEntityId(rs.getInt("related_entity_id"));
                user.setRelatedEntityType(rs.getString("related_entity_type"));
                user.setAccountStatus(rs.getString("account_status"));
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
