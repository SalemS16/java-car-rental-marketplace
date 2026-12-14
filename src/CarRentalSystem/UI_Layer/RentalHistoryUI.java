
package CarRentalSystem.UI_Layer;

import CarRentalSystem.DAO_Layer.RentalDAO;
import CarRentalSystem.Session.SessionManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;

public class RentalHistoryUI extends JFrame {

    private JTable rentalTable;
    private DefaultTableModel tableModel;

    public RentalHistoryUI() {

        setTitle("Rental History");
        setSize(1100, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== TITLE =====

        JLabel title = new JLabel(
                "My Rental History",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 28));

        title.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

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
        rentalTable.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(rentalTable);

        add(scrollPane, BorderLayout.CENTER);

        // ===== BOTTOM PANEL =====

        JPanel bottomPanel = new JPanel();

        bottomPanel.setBorder(
                BorderFactory.createEmptyBorder(12, 10, 12, 10)
        );

        JButton refreshBtn = new JButton("Refresh");
        JButton closeBtn = new JButton("Close");

        bottomPanel.add(refreshBtn);
        bottomPanel.add(closeBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        // ===== ACTIONS =====

        refreshBtn.addActionListener(e -> loadRentalHistory());

        closeBtn.addActionListener(e -> dispose());

        // ===== LOAD DATA =====

        loadRentalHistory();

        setVisible(true);
    }


    // ================= LOAD RENTAL HISTORY =================

    private void loadRentalHistory() {

        try {

            tableModel.setRowCount(0);

            String customerId = SessionManager.getCustomerId();

            if (customerId == null) {
                throw new Exception("No customer session found.");
            }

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

            if (tableModel.getRowCount() == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "You haven't rented any cars yet.",
                        "Rental History",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to load rental history: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
