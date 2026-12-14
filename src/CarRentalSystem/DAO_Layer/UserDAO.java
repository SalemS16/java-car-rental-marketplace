
package CarRentalSystem.DAO_Layer;

import CarRentalSystem.Database.DBConnection;
import CarRentalSystem.Session.SessionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    // ===== REGISTER NEW CUSTOMER =====

    public void registerUser(String fullName,
                             String username,
                             String email,
                             String phone,
                             String password) {

        String checkQuery =
                "SELECT 1 FROM customer WHERE username = ? OR email = ?";

        String insertQuery =
                "INSERT INTO customer " +
                        "(customer_id, customer_name, phone, email, username, password, role) " +
                        "VALUES (?, ?, ?, ?, ?, ?, 'CUSTOMER')";

        try (Connection conn = DBConnection.getConnection()) {

            // Check duplicate username or email
            try (PreparedStatement checkPs =
                         conn.prepareStatement(checkQuery)) {

                checkPs.setString(1, username);
                checkPs.setString(2, email);

                try (ResultSet rs = checkPs.executeQuery()) {

                    if (rs.next()) {
                        throw new IllegalArgumentException(
                                "Username or email is already registered."
                        );
                    }
                }
            }

            // Generate customer ID
            String customerId = "CUS" + System.currentTimeMillis();

            // Insert customer
            try (PreparedStatement insertPs =
                         conn.prepareStatement(insertQuery)) {

                insertPs.setString(1, customerId);
                insertPs.setString(2, fullName);
                insertPs.setString(3, phone);
                insertPs.setString(4, email);
                insertPs.setString(5, username);
                insertPs.setString(6, password);

                insertPs.executeUpdate();
            }

        } catch (IllegalArgumentException e) {

            throw e;

        } catch (Exception e) {

            e.printStackTrace();

            if (e instanceof SQLException) {

                SQLException sqlException = (SQLException) e;

                if ("23505".equals(sqlException.getSQLState())) {
                    throw new IllegalArgumentException(
                            "Username or email is already registered."
                    );
                }
            }

            throw new RuntimeException(
                    "Registration failed due to a database error.", e
            );
        }
    }


    // ===== LOGIN =====

    public boolean loginUser(String usernameOrEmail,
                             String password) {

        boolean isValid = false;

        try {

            Connection conn = DBConnection.getConnection();

            String query =
                    "SELECT * FROM customer " +
                            "WHERE (username = ? OR email = ?) " +
                            "AND password = ?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, usernameOrEmail);
            ps.setString(2, usernameOrEmail);
            ps.setString(3, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                isValid = true;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return isValid;
    }


    // ===== GET USER DETAILS =====

    public String[] getUserDetails(String usernameOrEmail) {

        String[] userData = null;

        try {

            Connection conn = DBConnection.getConnection();

            String query =
                    "SELECT customer_id, customer_name, username, email, role " +
                            "FROM customer " +
                            "WHERE username = ? OR email = ?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, usernameOrEmail);
            ps.setString(2, usernameOrEmail);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                userData = new String[] {
                        rs.getString("customer_id"),
                        rs.getString("customer_name"),
                        rs.getString("username"),
                        rs.getString("email"),
                        rs.getString("role")
                };
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return userData;
    }


    // ===== GET USERNAME BY EMAIL =====

    public String getUsernameByEmail(String email) {

        String username = null;

        try {

            Connection conn = DBConnection.getConnection();

            String query =
                    "SELECT username FROM customer WHERE email = ?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                username = rs.getString("username");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return username;
    }


    // ===== UPDATE PASSWORD =====

    public boolean updatePassword(String usernameOrEmail,
                                  String newPassword) {

        boolean updated = false;

        try {

            Connection conn = DBConnection.getConnection();

            String query =
                    "UPDATE customer SET password = ? " +
                            "WHERE username = ? OR email = ?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, newPassword);
            ps.setString(2, usernameOrEmail);
            ps.setString(3, usernameOrEmail);

            int rows = ps.executeUpdate();

            updated = rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return updated;
    }


    // ===== CHANGE PASSWORD =====

    public boolean changePassword(String customerId,
                                  String newPassword) {

        boolean updated = false;

        try {

            Connection conn = DBConnection.getConnection();

            String query =
                    "UPDATE customer SET password = ? " +
                            "WHERE customer_id = ?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, newPassword);
            ps.setString(2, customerId);

            int rows = ps.executeUpdate();

            updated = rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return updated;
    }


    // ===== UPDATE PROFILE =====

    public boolean updateProfile(String customerId,
                                 String name,
                                 String email,
                                 String phone) {

        boolean updated = false;

        try {

            Connection conn = DBConnection.getConnection();

            String query =
                    "UPDATE customer SET customer_name = ?, " +
                            "email = ?, phone = ? WHERE customer_id = ?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, customerId);

            int rows = ps.executeUpdate();

            updated = rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return updated;
    }


    // ===== GET CUSTOMER PROFILE =====
    public String[] getCustomerProfile(String customerId) {

        String query =
                "SELECT customer_id, customer_name, username, email, phone " +
                        "FROM customer WHERE customer_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, customerId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new String[] {
                            rs.getString("customer_id"),
                            rs.getString("customer_name"),
                            rs.getString("username"),
                            rs.getString("email"),
                            rs.getString("phone")
                    };
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Unable to load customer profile.", e);
        }

        return null;
    }

    // ===== VERIFY CURRENT PASSWORD =====
    public boolean verifyCurrentPassword(
            String customerId,
            String currentPassword) {

        String query =
                "SELECT 1 FROM customer " +
                        "WHERE customer_id = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, customerId);
            ps.setString(2, currentPassword);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // ===== UPDATE ADMIN USERNAME =====
    public boolean updateAdminUsername(
            String customerId,
            String newUsername) {

        String checkQuery =
                "SELECT 1 FROM customer " +
                        "WHERE username = ? AND customer_id <> ?";

        String updateQuery =
                "UPDATE customer SET username = ? " +
                        "WHERE customer_id = ? AND role = 'ADMIN'";

        try (Connection conn = DBConnection.getConnection()) {

            // Check whether username is already used
            try (PreparedStatement checkPs =
                         conn.prepareStatement(checkQuery)) {

                checkPs.setString(1, newUsername);
                checkPs.setString(2, customerId);

                try (ResultSet rs = checkPs.executeQuery()) {

                    if (rs.next()) {
                        throw new IllegalArgumentException(
                                "This username is already taken."
                        );
                    }
                }
            }

            // Update only the existing admin account
            try (PreparedStatement updatePs =
                         conn.prepareStatement(updateQuery)) {

                updatePs.setString(1, newUsername);
                updatePs.setString(2, customerId);

                return updatePs.executeUpdate() > 0;
            }

        } catch (IllegalArgumentException e) {

            throw e;

        } catch (Exception e) {

            e.printStackTrace();

            throw new RuntimeException(
                    "Unable to update admin username.", e
            );
        }
    }


    // ===== ADMIN: GET ALL CUSTOMERS =====

    public ResultSet getAllCustomers() {

        if (!"ADMIN".equalsIgnoreCase(SessionManager.getRole())) {
            throw new SecurityException("Admin access required.");
        }

        try {

            Connection conn = DBConnection.getConnection();

            String query =
                    "SELECT customer_id, customer_name, phone, email, " +
                            "username, role, created_at " +
                            "FROM customer " +
                            "WHERE role = 'CUSTOMER' " +
                            "ORDER BY created_at DESC";

            PreparedStatement ps = conn.prepareStatement(query);

            return ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();

            throw new RuntimeException(
                    "Unable to retrieve customers.", e
            );
        }
    }

}
