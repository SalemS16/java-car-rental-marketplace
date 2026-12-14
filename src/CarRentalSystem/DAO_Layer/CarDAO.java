
package CarRentalSystem.DAO_Layer;

import CarRentalSystem.Database.DBConnection;
import CarRentalSystem.Session.SessionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CarDAO {

    // ================= ADMIN SECURITY =================

    private void checkAdminAccess() {

        if (!"ADMIN".equalsIgnoreCase(SessionManager.getRole())) {
            throw new SecurityException(
                    "Access denied. Administrator privileges required."
            );
        }
    }


    // ================= ADD CAR =================

    public void addCar(String brand,
                       String model,
                       String category,
                       double pricePerDay,
                       String location,
                       String ownerId) {

        checkAdminAccess();

        if (pricePerDay <= 0) {
            throw new IllegalArgumentException(
                    "Price per day must be greater than zero."
            );
        }

        String carId = "CAR" + System.currentTimeMillis();

        String query =
                "INSERT INTO car " +
                        "(car_id, brand, model, category, " +
                        "price_per_day, available, owner_id, location) " +
                        "VALUES (?, ?, ?, ?, ?, true, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, carId);
            ps.setString(2, brand);
            ps.setString(3, model);
            ps.setString(4, category);
            ps.setDouble(5, pricePerDay);
            ps.setString(6, ownerId);
            ps.setString(7, location);

            ps.executeUpdate();

            System.out.println("Car inserted successfully: " + carId);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to add car: " + e.getMessage(), e
            );
        }
    }


    // ================= GET ALL CARS =================

    public ResultSet getAllCars() {

        checkAdminAccess();

        try {

            Connection conn = DBConnection.getConnection();

            String query =
                    "SELECT * FROM car ORDER BY car_id";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            return ps.executeQuery();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to retrieve fleet: " + e.getMessage(), e
            );
        }
    }


    // ================= UPDATE CAR =================

    public boolean updateCar(String carId,
                             String brand,
                             String model,
                             String category,
                             double pricePerDay,
                             String location) {

        checkAdminAccess();

        if (pricePerDay <= 0) {
            throw new IllegalArgumentException(
                    "Price per day must be greater than zero."
            );
        }

        String query =
                "UPDATE car SET " +
                        "brand = ?, model = ?, category = ?, " +
                        "price_per_day = ?, location = ? " +
                        "WHERE car_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, brand);
            ps.setString(2, model);
            ps.setString(3, category);
            ps.setDouble(4, pricePerDay);
            ps.setString(5, location);
            ps.setString(6, carId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to update car: " + e.getMessage(), e
            );
        }
    }


    // ================= DELETE CAR =================

    public boolean deleteCar(String carId) {

        checkAdminAccess();

        // Preserve cars that have rental records.
        String query =
                "DELETE FROM car " +
                        "WHERE car_id = ? " +
                        "AND NOT EXISTS (" +
                        "SELECT 1 FROM rental WHERE rental.car_id = car.car_id" +
                        ")";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, carId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to delete car: " + e.getMessage(), e
            );
        }
    }


    // ================= UPDATE AVAILABILITY =================

    public boolean updateAvailability(String carId,
                                      boolean available) {

        checkAdminAccess();

        String query =
                "UPDATE car SET available = ? " +
                        "WHERE car_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setBoolean(1, available);
            ps.setString(2, carId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to update availability: " + e.getMessage(), e
            );
        }
    }


    // ================= GET AVAILABLE CARS =================

    public ResultSet getAvailableCarsByLocation(String location) {

        ResultSet rs = null;

        try {

            Connection conn = DBConnection.getConnection();

            String query =
                    "SELECT * FROM car " +
                            "WHERE location = ? " +
                            "AND available = true";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            ps.setString(1, location);

            rs = ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return rs;
    }


    // ================= GET OWNER CARS =================

    public ResultSet getCarsByOwner(String ownerId) {

        ResultSet rs = null;

        try {

            Connection conn = DBConnection.getConnection();

            String query =
                    "SELECT * FROM car " +
                            "WHERE owner_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(query);

            ps.setString(1, ownerId);

            rs = ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return rs;
    }

}
