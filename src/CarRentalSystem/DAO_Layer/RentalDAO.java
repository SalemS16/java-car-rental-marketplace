
package CarRentalSystem.DAO_Layer;

import CarRentalSystem.Database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import CarRentalSystem.Session.SessionManager;

public class RentalDAO {

    // ================= RENT CAR =================

    public void rentCar(String carId,
                        String customerId,
                        int days,
                        double totalPrice) {

        if (days <= 0 || totalPrice <= 0) {
            throw new IllegalArgumentException(
                    "Invalid rental duration or price."
            );
        }

        String updateCarQuery =
                "UPDATE car SET available = false " +
                        "WHERE car_id = ? AND available = true";

        String insertRentalQuery =
                "INSERT INTO rental " +
                        "(car_id, customer_id, days, total_price, " +
                        "rental_date, status) " +
                        "VALUES (?, ?, ?, ?, CURRENT_TIMESTAMP, 'ACTIVE')";

        try (Connection conn = DBConnection.getConnection()) {

            conn.setAutoCommit(false);

            try {

                // Check and reserve the car atomically
                try (PreparedStatement carPs =
                             conn.prepareStatement(updateCarQuery)) {

                    carPs.setString(1, carId);

                    int updated = carPs.executeUpdate();

                    if (updated == 0) {
                        throw new SQLException(
                                "Car is unavailable or does not exist."
                        );
                    }
                }

                // Create rental record
                try (PreparedStatement rentalPs =
                             conn.prepareStatement(insertRentalQuery)) {

                    rentalPs.setString(1, carId);
                    rentalPs.setString(2, customerId);
                    rentalPs.setInt(3, days);
                    rentalPs.setDouble(4, totalPrice);

                    rentalPs.executeUpdate();
                }

                conn.commit();

            } catch (Exception e) {

                conn.rollback();
                throw e;

            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to rent car: " + e.getMessage(), e
            );
        }
    }


    // ================= GET CUSTOMER RENTALS =================

    public ResultSet getCustomerRentals(String customerId) {

        ResultSet rs = null;

        try {

            Connection conn = DBConnection.getConnection();

            String query =
                    "SELECT r.rental_id, " +
                            "r.car_id, " +
                            "c.brand, " +
                            "c.model, " +
                            "r.days, " +
                            "r.total_price, " +
                            "r.rental_date, " +
                            "r.status, " +
                            "r.return_date " +
                            "FROM rental r " +
                            "JOIN car c ON r.car_id = c.car_id " +
                            "WHERE r.customer_id = ? " +
                            "ORDER BY r.rental_date DESC";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            ps.setString(1, customerId);

            rs = ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return rs;
    }


    // ================= RETURN CAR =================

    public void returnCar(int rentalId,
                          String carId,
                          String customerId) {

        String returnQuery =
                "UPDATE rental " +
                        "SET status = 'RETURNED', " +
                        "return_date = CURRENT_TIMESTAMP " +
                        "WHERE rental_id = ? " +
                        "AND car_id = ? " +
                        "AND customer_id = ? " +
                        "AND status = 'ACTIVE'";

        String updateCarQuery =
                "UPDATE car SET available = true " +
                        "WHERE car_id = ? AND available = false";

        try (Connection conn = DBConnection.getConnection()) {

            conn.setAutoCommit(false);

            try {

                // Verify rental ownership and active status
                try (PreparedStatement rentalPs =
                             conn.prepareStatement(returnQuery)) {

                    rentalPs.setInt(1, rentalId);
                    rentalPs.setString(2, carId);
                    rentalPs.setString(3, customerId);

                    int updated = rentalPs.executeUpdate();

                    if (updated == 0) {
                        throw new SQLException(
                                "Active rental not found or access denied."
                        );
                    }
                }

                // Make vehicle available again
                try (PreparedStatement carPs =
                             conn.prepareStatement(updateCarQuery)) {

                    carPs.setString(1, carId);

                    int updated = carPs.executeUpdate();

                    if (updated == 0) {
                        throw new SQLException(
                                "Unable to update vehicle availability."
                        );
                    }
                }

                conn.commit();

            } catch (Exception e) {

                conn.rollback();
                throw e;

            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to return car: " + e.getMessage(), e
            );
        }
    }


    // Compatibility overload for existing test code.
    // Production customer returns should use the 3-parameter method.
    @Deprecated
    public void returnCar(int rentalId, String carId) {

        String returnQuery =
                "UPDATE rental " +
                        "SET status = 'RETURNED', " +
                        "return_date = CURRENT_TIMESTAMP " +
                        "WHERE rental_id = ? " +
                        "AND car_id = ? " +
                        "AND status = 'ACTIVE'";

        String updateCarQuery =
                "UPDATE car SET available = true " +
                        "WHERE car_id = ? AND available = false";

        try (Connection conn = DBConnection.getConnection()) {

            conn.setAutoCommit(false);

            try {

                try (PreparedStatement ps =
                             conn.prepareStatement(returnQuery)) {

                    ps.setInt(1, rentalId);
                    ps.setString(2, carId);

                    if (ps.executeUpdate() == 0) {
                        throw new SQLException("Active rental not found.");
                    }
                }

                try (PreparedStatement ps =
                             conn.prepareStatement(updateCarQuery)) {

                    ps.setString(1, carId);

                    if (ps.executeUpdate() == 0) {
                        throw new SQLException(
                                "Unable to update car availability."
                        );
                    }
                }

                conn.commit();

            } catch (Exception e) {

                conn.rollback();
                throw e;
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to return car: " + e.getMessage(), e
            );
        }
    }

    // ================= ADMIN: GET ALL RENTALS =================

    public ResultSet getAllRentals() {

        // Admin access verification
        if (!"ADMIN".equalsIgnoreCase(SessionManager.getRole())) {
            throw new SecurityException("Admin access required.");
        }

        try {

            Connection conn = DBConnection.getConnection();

            String query =
                    "SELECT " +
                            "r.rental_id, " +
                            "r.customer_id, " +
                            "cu.customer_name, " +
                            "cu.phone, " +
                            "cu.email, " +
                            "r.car_id, " +
                            "c.brand, " +
                            "c.model, " +
                            "r.days, " +
                            "r.total_price, " +
                            "r.rental_date, " +
                            "r.status, " +
                            "r.return_date " +
                            "FROM rental r " +
                            "JOIN customer cu ON r.customer_id = cu.customer_id " +
                            "JOIN car c ON r.car_id = c.car_id " +
                            "ORDER BY r.rental_date DESC";

            PreparedStatement ps = conn.prepareStatement(query);

            return ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();

            throw new RuntimeException(
                    "Unable to retrieve rental history.", e
            );
        }
    }

}
