
package CarRentalSystem.UI_Layer;

import CarRentalSystem.DAO_Layer.RentalDAO;
import CarRentalSystem.Session.SessionManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;

public class MyRentalsPanel extends JPanel {

    private JTable rentalTable;
    private DefaultTableModel tableModel;

    public MyRentalsPanel() {

        setLayout(new BorderLayout());

        // ===== TITLE =====
        JLabel title = new JLabel("My Rentals", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        add(title, BorderLayout.NORTH);

        // ===== TABLE =====
        String[] columns = {
                "Rental ID",
                "Car ID",
                "Brand",
                "Model",
                "Days",
                "Total Price",
                "Rental Date",
                "Status",
                "Return Date"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        rentalTable = new JTable(tableModel);
        rentalTable.setRowHeight(28);
        rentalTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(rentalTable);
        add(scrollPane, BorderLayout.CENTER);

        // ===== LOAD RENTALS =====
        loadRentals();
    }

    // ================= LOAD RENTAL HISTORY =================
    private void loadRentals() {

        try {

            tableModel.setRowCount(0);

            String customerId = SessionManager.getCustomerId();

            RentalDAO dao = new RentalDAO();

            ResultSet rs = dao.getCustomerRentals(customerId);

            if (rs == null) {
                throw new Exception("Unable to retrieve rental records.");
            }

            while (rs.next()) {

                tableModel.addRow(new Object[] {
                        rs.getInt("rental_id"),
                        rs.getString("car_id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getInt("days"),
                        rs.getDouble("total_price"),
                        rs.getTimestamp("rental_date"),
                        rs.getString("status"),
                        rs.getTimestamp("return_date")
                });
            }

            rs.close();

            // No popup when the customer has no rental history.
            // The table simply remains empty.

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to load rentals: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
