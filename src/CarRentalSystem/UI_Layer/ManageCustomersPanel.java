
package CarRentalSystem.UI_Layer;

import CarRentalSystem.DAO_Layer.UserDAO;
import CarRentalSystem.Session.SessionManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.sql.ResultSet;

public class ManageCustomersPanel extends JPanel {

    private final UserDAO userDAO;

    private JTable customerTable;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;
    private JTextField searchField;

    public ManageCustomersPanel() {

        userDAO = new UserDAO();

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
        createSearchPanel();
        createCustomerTable();
        createBottomPanel();

        loadCustomers();
    }

    // ===== HEADER =====

    private void createHeader() {

        JLabel heading = new JLabel("Manage Customers");
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(new Color(35, 45, 60));

        JLabel subtitle = new JLabel(
                "View and search registered customer accounts"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(Color.GRAY);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        header.add(heading, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout(10, 10));
        topPanel.setOpaque(false);

        topPanel.add(header, BorderLayout.NORTH);

        add(topPanel, BorderLayout.NORTH);
    }

    // ===== SEARCH =====

    private void createSearchPanel() {

        searchField = new JTextField(25);
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");

        searchButton.addActionListener(e -> searchCustomers());

        clearButton.addActionListener(e -> {
            searchField.setText("");
            sorter.setRowFilter(null);
        });

        searchField.addActionListener(e -> searchCustomers());

        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 10)
        );

        searchPanel.setOpaque(false);

        JLabel searchLabel = new JLabel("Search Customer:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 13));

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(clearButton);

        JPanel topPanel = (JPanel) getComponent(0);
        topPanel.add(searchPanel, BorderLayout.SOUTH);
    }

    // ===== CUSTOMER TABLE =====

    private void createCustomerTable() {

        String[] columns = {
                "Customer ID",
                "Customer Name",
                "Phone",
                "Email",
                "Username",
                "Role",
                "Registered On"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        customerTable = new JTable(tableModel);

        customerTable.setRowHeight(30);
        customerTable.setFont(new Font("Arial", Font.PLAIN, 13));
        customerTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        customerTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        customerTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );

        customerTable.getColumnModel().getColumn(0).setPreferredWidth(150);
        customerTable.getColumnModel().getColumn(1).setPreferredWidth(160);
        customerTable.getColumnModel().getColumn(2).setPreferredWidth(110);
        customerTable.getColumnModel().getColumn(3).setPreferredWidth(200);
        customerTable.getColumnModel().getColumn(4).setPreferredWidth(120);
        customerTable.getColumnModel().getColumn(5).setPreferredWidth(90);
        customerTable.getColumnModel().getColumn(6).setPreferredWidth(160);

        sorter = new TableRowSorter<>(tableModel);
        customerTable.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(customerTable);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220))
        );

        add(scrollPane, BorderLayout.CENTER);
    }

    // ===== BOTTOM PANEL =====

    private void createBottomPanel() {

        JButton refreshButton = new JButton("Refresh Customers");

        refreshButton.addActionListener(e -> {
            searchField.setText("");
            sorter.setRowFilter(null);
            loadCustomers();
        });

        JPanel bottomPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        bottomPanel.setOpaque(false);
        bottomPanel.add(refreshButton);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    // ===== LOAD CUSTOMERS =====

    private void loadCustomers() {

        tableModel.setRowCount(0);

        try {

            ResultSet rs = userDAO.getAllCustomers();

            if (rs == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Unable to retrieve customer records."
                );
                return;
            }

            try {

                while (rs.next()) {

                    Object[] row = {
                            rs.getString("customer_id"),
                            rs.getString("customer_name"),
                            rs.getString("phone"),
                            rs.getString("email"),
                            rs.getString("username"),
                            rs.getString("role"),
                            rs.getTimestamp("created_at")
                    };

                    tableModel.addRow(row);
                }

            } finally {
                rs.close();
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error loading customers: " + ex.getMessage()
            );

            ex.printStackTrace();
        }
    }

    // ===== SEARCH CUSTOMERS =====

    private void searchCustomers() {

        String keyword = searchField.getText().trim();

        if (keyword.isEmpty()) {
            sorter.setRowFilter(null);
            return;
        }

        try {

            sorter.setRowFilter(
                    RowFilter.regexFilter(
                            "(?i)" + java.util.regex.Pattern.quote(keyword)
                    )
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to search customers."
            );
        }
    }
}

