
package com.ndagani;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthService {

    // Authenticate user using the database
    public static String authenticate(
            String username,
            String password) throws SQLException {

        String sql = """
                SELECT password_hash, role
                FROM users
                WHERE username = ?
                """;

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username.trim());

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String storedHash =
                            rs.getString("password_hash");

                    String role =
                            rs.getString("role");

                    boolean valid = PasswordUtil.verifyPassword(
                            password,
                            storedHash
                    );

                    if (valid) {
                        return role;
                    }
                }
            }
        }

        return null;
    }
}
