
package CarRentalSystem.DAO_Layer;

import CarRentalSystem.Database.DBConnection;
import CarRentalSystem.Session.SessionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ReportsDAO {

    // ===== ADMIN SECURITY =====

    private void checkAdminAccess() {

        if (!"ADMIN".equalsIgnoreCase(SessionManager.getRole())) {
            throw new SecurityException(
                    "Admin access required."
            );
        }
    }

    // ===== GET DASHBOARD SUMMARY =====

    public Map<String, Number> getSummary() {

        checkAdminAccess();

        Map<String, Number> summary = new LinkedHashMap<>();

        String query =
                "SELECT " +

                        "(SELECT COUNT(*) FROM car) AS total_vehicles, " +

                        "(SELECT COUNT(*) FROM car WHERE available = true) " +
                        "AS available_vehicles, " +

                        "(SELECT COUNT(*) FROM car WHERE available = false) " +
                        "AS unavailable_vehicles, " +

                        "(SELECT COUNT(*) FROM customer " +
                        "WHERE role = 'CUSTOMER') AS total_customers, " +

                        "(SELECT COUNT(*) FROM rental) AS total_rentals, " +

                        "(SELECT COUNT(*) FROM rental " +
                        "WHERE status = 'ACTIVE') AS active_rentals, " +

                        "(SELECT COUNT(*) FROM rental " +
                        "WHERE status = 'RETURNED') AS returned_rentals, " +

                        "(SELECT COALESCE(SUM(total_price), 0) FROM rental) " +
                        "AS total_rental_value, " +

                        "(SELECT COALESCE(SUM(total_price), 0) " +
                        "FROM rental WHERE status = 'RETURNED') " +
                        "AS completed_rental_revenue";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                summary.put(
                        "totalVehicles",
                        rs.getLong("total_vehicles")
                );

                summary.put(
                        "availableVehicles",
                        rs.getLong("available_vehicles")
                );

                summary.put(
                        "unavailableVehicles",
                        rs.getLong("unavailable_vehicles")
                );

                summary.put(
                        "totalCustomers",
                        rs.getLong("total_customers")
                );

                summary.put(
                        "totalRentals",
                        rs.getLong("total_rentals")
                );

                summary.put(
                        "activeRentals",
                        rs.getLong("active_rentals")
                );

                summary.put(
                        "returnedRentals",
                        rs.getLong("returned_rentals")
                );

                summary.put(
                        "totalRentalValue",
                        rs.getDouble("total_rental_value")
                );

                summary.put(
                        "completedRevenue",
                        rs.getDouble("completed_rental_revenue")
                );
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to generate summary report: " +
                            e.getMessage(), e
            );
        }

        return summary;
    }

    // ===== GET MOST RENTED VEHICLES =====

    public List<Object[]> getMostRentedCars() {

        checkAdminAccess();

        List<Object[]> cars = new ArrayList<>();

        String query =
                "SELECT c.car_id, c.brand, c.model, " +
                        "COUNT(r.rental_id) AS rental_count, " +
                        "COALESCE(SUM(r.total_price), 0) AS rental_value " +
                        "FROM car c " +
                        "LEFT JOIN rental r ON c.car_id = r.car_id " +
                        "GROUP BY c.car_id, c.brand, c.model " +
                        "ORDER BY rental_count DESC, rental_value DESC " +
                        "LIMIT 5";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Object[] row = {
                        rs.getString("car_id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getLong("rental_count"),
                        rs.getDouble("rental_value")
                };

                cars.add(row);
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to retrieve popular vehicles: " +
                            e.getMessage(), e
            );
        }

        return cars;
    }
}

