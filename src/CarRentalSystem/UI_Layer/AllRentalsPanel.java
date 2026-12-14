
package CarRentalSystem.UI_Layer;

import CarRentalSystem.DAO_Layer.RentalDAO;
import CarRentalSystem.Session.SessionManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.sql.ResultSet;

public class AllRentalsPanel extends JPanel {

    private final RentalDAO rentalDAO;

    private JTable rentalTable;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;

    private JTextField searchField;
    private JComboBox<String> statusFilter;

    public AllRentalsPanel() {

        rentalDAO = new RentalDAO();

        if (!"ADMIN".equalsIgnoreCase(SessionManager.getRole())) {
            JOptionPane.showMessageDialog(
                    this,
                    "Access denied. Admin privileges required."
            );
            return;
        }

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        createHeader();
        createTable();
        createBottomPanel();

        loadRentals();
    }

    // ===== HEADER AND SEARCH =====

    private void createHeader() {

        JLabel heading = new JLabel("All Rentals - Rental History");
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(new Color(35, 45, 60));

        JLabel subtitle = new JLabel(
                "Monitor all customer rentals, active bookings and returned vehicles."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(Color.GRAY);

        JPanel header = new JPanel(new BorderLayout(10, 12));
        header.setOpaque(false);

        header.add(heading, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.CENTER);

        // Search and filter controls
        searchField = new JTextField(20);

        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");

        statusFilter = new JComboBox<>(
                new String[]{"All Rentals", "ACTIVE", "RETURNED"}
        );

        searchButton.addActionListener(e -> applyFilters());

        clearButton.addActionListener(e -> {
            searchField.setText("");
            statusFilter.setSelectedIndex(0);
            applyFilters();
        });

        searchField.addActionListener(e -> applyFilters());
        statusFilter.addActionListener(e -> applyFilters());

        JPanel controls = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 8)
        );

        controls.setOpaque(false);

        controls.add(new JLabel("Search:"));
        controls.add(searchField);
        controls.add(searchButton);
        controls.add(clearButton);
        controls.add(new JLabel("Status:"));
        controls.add(statusFilter);

        JPanel topPanel = new JPanel(new BorderLayout(5, 10));
        topPanel.setOpaque(false);

        topPanel.add(header, BorderLayout.NORTH);
        topPanel.add(controls, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
    }

    // ===== RENTAL TABLE =====

    private void createTable() {

        String[] columns = {
                "Rental ID",
                "Customer ID",
                "Customer Name",
                "Phone",
                "Email",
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
        rentalTable.setFont(new Font("Arial", Font.PLAIN, 12));

        rentalTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        rentalTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        rentalTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        int[] widths = {
                80, 140, 150, 110, 190, 140, 110,
                110, 60, 100, 160, 100, 160
        };

        for (int i = 0; i < widths.length; i++) {
            rentalTable.getColumnModel()
                    .getColumn(i)
                    .setPreferredWidth(widths[i]);
        }

        sorter = new TableRowSorter<>(tableModel);
        rentalTable.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(rentalTable);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 220, 220)
                )
        );

        add(scrollPane, BorderLayout.CENTER);
    }

    // ===== BOTTOM PANEL =====

    private void createBottomPanel() {

        JButton refreshButton = new JButton("Refresh Rentals");

        refreshButton.addActionListener(e -> {

            searchField.setText("");
            statusFilter.setSelectedIndex(0);

            loadRentals();
        });

        JPanel bottomPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        bottomPanel.setOpaque(false);
        bottomPanel.add(refreshButton);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    // ===== LOAD RENTAL HISTORY =====

    private void loadRentals() {

        tableModel.setRowCount(0);

        try {

            ResultSet rs = rentalDAO.getAllRentals();

            if (rs == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to retrieve rental records."
                );

                return;
            }

            try {

                while (rs.next()) {

                    Object[] row = {

                            rs.getInt("rental_id"),
                            rs.getString("customer_id"),
                            rs.getString("customer_name"),
                            rs.getString("phone"),
                            rs.getString("email"),
                            rs.getString("car_id"),
                            rs.getString("brand"),
                            rs.getString("model"),
                            rs.getInt("days"),
                            rs.getDouble("total_price"),
                            rs.getTimestamp("rental_date"),
                            rs.getString("status"),
                            rs.getTimestamp("return_date")

                    };

                    tableModel.addRow(row);
                }

            } finally {
                rs.close();
            }

            applyFilters();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error loading rental history: " + ex.getMessage()
            );

            ex.printStackTrace();
        }
    }

    // ===== SEARCH AND STATUS FILTER =====

    private void applyFilters() {

        String keyword = searchField.getText().trim();

        String selectedStatus =
                statusFilter.getSelectedItem().toString();

        RowFilter<DefaultTableModel, Integer> filter =
                new RowFilter<DefaultTableModel, Integer>() {

                    @Override
                    public boolean include(
                            Entry<? extends DefaultTableModel,
                                    ? extends Integer> entry) {

                        // Search across all table columns
                        boolean matchesSearch = keyword.isEmpty();

                        if (!matchesSearch) {

                            for (int i = 0; i < entry.getValueCount(); i++) {

                                String value = String.valueOf(
                                        entry.getValue(i)
                                );

                                if (value.toLowerCase().contains(
                                        keyword.toLowerCase()
                                )) {

                                    matchesSearch = true;
                                    break;
                                }
                            }
                        }

                        // Status filtering
                        String status = String.valueOf(
                                entry.getValue(11)
                        );

                        boolean matchesStatus =
                                selectedStatus.equals("All Rentals")
                                        || selectedStatus.equalsIgnoreCase(status);

                        return matchesSearch && matchesStatus;
                    }
                };

        sorter.setRowFilter(filter);
    }
}

