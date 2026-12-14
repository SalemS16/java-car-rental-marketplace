
package CarRentalSystem.UI_Layer;

import CarRentalSystem.DAO_Layer.RentalDAO;
import CarRentalSystem.Session.SessionManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;

public class ReturnCarUI extends JPanel {

    private JTable rentalTable;
    private DefaultTableModel tableModel;

    public ReturnCarUI() {

        setLayout(new BorderLayout());

        // ===== TITLE =====
        JLabel title = new JLabel("Return Car", SwingConstants.CENTER);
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
                "Rental Date"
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

        // ===== BOTTOM PANEL =====
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        JButton returnBtn = new JButton("Return Selected Car");
        returnBtn.setFont(new Font("Arial", Font.BOLD, 18));
        returnBtn.setPreferredSize(new Dimension(260, 45));

        bottomPanel.add(returnBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        // ===== LOAD DATA =====
        loadRentals();

        // ===== ACTION =====
        returnBtn.addActionListener(e -> returnCar());
    }

    // ================= LOAD ACTIVE RENTALS =================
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

                String status = rs.getString("status");

                // Display only active rentals
                if ("ACTIVE".equalsIgnoreCase(status)) {

                    tableModel.addRow(new Object[] {
                            rs.getInt("rental_id"),
                            rs.getString("car_id"),
                            rs.getString("brand"),
                            rs.getString("model"),
                            rs.getInt("days"),
                            rs.getDouble("total_price"),
                            rs.getTimestamp("rental_date")
                    });
                }
            }

            rs.close();

            // No popup when there are no active rentals.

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

    // ================= RETURN CAR =================
    private void returnCar() {

        try {

            int selectedRow = rentalTable.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a rental."
                );

                return;
            }

            int rentalId = Integer.parseInt(
                    tableModel.getValueAt(selectedRow, 0).toString()
            );

            String carId = tableModel.getValueAt(
                    selectedRow, 1
            ).toString();

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Confirm return for Car ID: " + carId + "?",
                    "Return Confirmation",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            RentalDAO dao = new RentalDAO();

            dao.returnCar(
                    rentalId,
                    carId,
                    SessionManager.getCustomerId()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Car Returned Successfully!",
                    "Return Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

            // Refresh active rentals
            loadRentals();

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Return failed: " + e.getMessage(),
                    "Return Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
