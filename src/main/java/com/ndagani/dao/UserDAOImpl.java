
package com.ndagani.dao;

import com.ndagani.Database;
import com.ndagani.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * JDBC implementation of UserDAO.
 */
public class UserDAOImpl implements UserDAO {

    /**
     * Finds a user by username.
     *
     * @param username username to search for
     * @return matching user, or null if not found
     * @throws SQLException if a database error occurs
     */
    @Override
    public User findByUsername(String username)
            throws SQLException {

        String sql = """
                SELECT user_id, username, password_hash, role
                FROM users
                WHERE username = ?
                """;

        try (Connection connection = Database.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    return new User(
                            result.getInt("user_id"),
                            result.getString("username"),
                            result.getString("password_hash"),
                            result.getString("role")
                    );
                }
            }
        }

        return null;
    }
}
