
package CarRentalSystem.UI_Layer;

import CarRentalSystem.DAO_Layer.ReportsDAO;
import CarRentalSystem.Session.SessionManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class ReportsPanel extends JPanel {

    private final ReportsDAO reportsDAO;

    private JPanel summaryPanel;
    private DefaultTableModel tableModel;

    private final NumberFormat currencyFormat =
            NumberFormat.getCurrencyInstance(
                    new Locale("en", "IN")
            );

    public ReportsPanel() {

        reportsDAO = new ReportsDAO();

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
        createSummaryPanel();
        createPopularCarsPanel();

        loadReports();
    }

    // ===== HEADER =====

    private void createHeader() {

        JLabel heading = new JLabel("Reports & Analytics");

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(new Color(35, 45, 60));

        JLabel subtitle = new JLabel(
                "Business overview and rental performance"
        );

        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(Color.GRAY);

        JButton refreshButton = new JButton("Refresh Reports");

        refreshButton.addActionListener(e -> loadReports());

        JPanel header = new JPanel(new BorderLayout());

        header.setOpaque(false);
        header.add(heading, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.CENTER);
        header.add(refreshButton, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
    }

    // ===== SUMMARY CARDS =====

    private void createSummaryPanel() {

        summaryPanel = new JPanel(new GridLayout(3, 3, 12, 12));

        summaryPanel.setOpaque(false);

        add(summaryPanel, BorderLayout.CENTER);
    }

    private JPanel createCard(
            String title,
            String value,
            Color accentColor) {

        JPanel card = new JPanel(new BorderLayout(5, 10));

        card.setBackground(Color.WHITE);
        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                                0, 4, 0, 0, accentColor
                        ),
                        BorderFactory.createEmptyBorder(
                                15, 15, 15, 15
                        )
                )
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        titleLabel.setForeground(Color.GRAY);

        JLabel valueLabel = new JLabel(value);

        valueLabel.setFont(
                new Font("Arial", Font.BOLD, 23)
        );

        valueLabel.setForeground(new Color(35, 45, 60));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    // ===== POPULAR VEHICLES =====

    private void createPopularCarsPanel() {

        String[] columns = {
                "Car ID",
                "Brand",
                "Model",
                "Total Rentals",
                "Rental Value"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable popularCarsTable = new JTable(tableModel);

        popularCarsTable.setRowHeight(28);

        popularCarsTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        JScrollPane scrollPane = new JScrollPane(popularCarsTable);

        JPanel popularPanel = new JPanel(new BorderLayout(10, 10));

        popularPanel.setBackground(Color.WHITE);

        popularPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 220, 220)
                        ),
                        BorderFactory.createEmptyBorder(
                                12, 12, 12, 12
                        )
                )
        );

        JLabel title = new JLabel("Top 5 Most Rented Vehicles");

        title.setFont(
                new Font("Arial", Font.BOLD, 17)
        );

        popularPanel.add(title, BorderLayout.NORTH);
        popularPanel.add(scrollPane, BorderLayout.CENTER);

        add(popularPanel, BorderLayout.SOUTH);
    }

    // ===== LOAD REPORTS =====

    private void loadReports() {

        try {

            Map<String, Number> summary =
                    reportsDAO.getSummary();

            summaryPanel.removeAll();

            summaryPanel.add(createCard(
                    "Total Vehicles",
                    getValue(summary, "totalVehicles"),
                    new Color(52, 152, 219)
            ));

            summaryPanel.add(createCard(
                    "Available Vehicles",
                    getValue(summary, "availableVehicles"),
                    new Color(46, 204, 113)
            ));

            summaryPanel.add(createCard(
                    "Unavailable Vehicles",
                    getValue(summary, "unavailableVehicles"),
                    new Color(231, 76, 60)
            ));

            summaryPanel.add(createCard(
                    "Registered Customers",
                    getValue(summary, "totalCustomers"),
                    new Color(155, 89, 182)
            ));

            summaryPanel.add(createCard(
                    "Total Rentals",
                    getValue(summary, "totalRentals"),
                    new Color(52, 73, 94)
            ));

            summaryPanel.add(createCard(
                    "Active Rentals",
                    getValue(summary, "activeRentals"),
                    new Color(241, 196, 15)
            ));

            summaryPanel.add(createCard(
                    "Returned Rentals",
                    getValue(summary, "returnedRentals"),
                    new Color(26, 188, 156)
            ));

            summaryPanel.add(createCard(
                    "Total Rental Value",
                    formatCurrency(summary.get("totalRentalValue")),
                    new Color(41, 128, 185)
            ));

            summaryPanel.add(createCard(
                    "Completed Revenue",
                    formatCurrency(summary.get("completedRevenue")),
                    new Color(39, 174, 96)
            ));

            // Load popular vehicles

            tableModel.setRowCount(0);

            List<Object[]> cars =
                    reportsDAO.getMostRentedCars();

            for (Object[] car : cars) {

                tableModel.addRow(new Object[]{

                        car[0],
                        car[1],
                        car[2],
                        car[3],
                        formatCurrency((Number) car[4])

                });
            }

            summaryPanel.revalidate();
            summaryPanel.repaint();

            revalidate();
            repaint();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load reports: " + ex.getMessage()
            );

            ex.printStackTrace();
        }
    }

    // ===== HELPER METHODS =====

    private String getValue(
            Map<String, Number> summary,
            String key) {

        Number value = summary.get(key);

        return value == null ? "0" : value.toString();
    }

    private String formatCurrency(Number value) {

        return currencyFormat.format(
                value == null ? 0 : value.doubleValue()
        );
    }
}
