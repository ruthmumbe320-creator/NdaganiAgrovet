
package com.ndagani.dao;

import com.ndagani.model.User;
import java.sql.SQLException;

/**
 * Defines database operations for users.
 */
public interface UserDAO {

    /**
     * Finds a user using their username.
     *
     * @param username username to search for
     * @return matching user, or null if not found
     * @throws SQLException if a database error occurs
     */
    User findByUsername(String username) throws SQLException;
}
