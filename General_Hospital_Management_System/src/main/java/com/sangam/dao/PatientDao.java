package com.sangam.dao;

import com.sangam.config.DatabaseConfig;
import com.sangam.model.PatientModel;
import org.mindrot.jbcrypt.BCrypt;
import java.sql.*;

public class PatientDao {

    public boolean registerUser(PatientModel user) {
        String query = "INSERT INTO users_new (firstname, lastname, gmail, password) VALUES (?, ?, ?, ?)";

        String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, user.getFirstName());
            pstmt.setString(2, user.getLastName());
            pstmt.setString(3, user.getGmail());
            pstmt.setString(4, hashedPassword);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error during registration: " + e.getMessage());
            return false;
        }
    }

    public PatientModel validateUser(String gmail, String password) {
        String query = "SELECT id, firstname, lastname, gmail, password FROM users_new WHERE gmail = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, gmail);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String storedHash = rs.getString("password");

                if (BCrypt.checkpw(password, storedHash)) {
                    PatientModel user = new PatientModel();
                    user.setId(rs.getInt("id"));
                    user.setFirstName(rs.getString("firstname"));
                    user.setLastName(rs.getString("lastname"));
                    user.setGmail(rs.getString("gmail"));

                    return user;
                }
            }

        } catch (SQLException e) {
            System.err.println("Error during validation: " + e.getMessage());
        }
        return null;
    }
}