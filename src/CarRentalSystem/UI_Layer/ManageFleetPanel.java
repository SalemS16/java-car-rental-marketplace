
package CarRentalSystem.UI_Layer;

import CarRentalSystem.DAO_Layer.CarDAO;
import CarRentalSystem.Session.SessionManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;

public class ManageFleetPanel extends JPanel {

    private final CarDAO carDAO;
    private JTable carTable;
    private DefaultTableModel tableModel;

    public ManageFleetPanel() {

        carDAO = new CarDAO();

        if (!"ADMIN".equalsIgnoreCase(SessionManager.getRole())) {
            JOptionPane.showMessageDialog(
                    this,
                    "Access denied. Admin privileges required."
            );
            return;
        }

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        createHeader();
        createTable();
        createButtons();

        loadCars();
    }

    private void createHeader() {

        JLabel heading = new JLabel("Manage Company Fleet");
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(new Color(35, 45, 60));

        JLabel subtitle = new JLabel(
                "View, add, update and manage company vehicles"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(Color.GRAY);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(heading, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);

        add(header, BorderLayout.NORTH);
    }

    private void createTable() {

        String[] columns = {
                "Car ID",
                "Brand",
                "Model",
                "Category",
                "Price Per Day",
                "Available",
                "Owner ID",
                "Location"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        carTable = new JTable(tableModel);
        carTable.setRowHeight(28);
        carTable.setFont(new Font("Arial", Font.PLAIN, 13));
        carTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );
        carTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(carTable);
        scrollPane.setBorder(
                BorderFactory.createEmptyBorder(10, 0, 10, 0)
        );

        add(scrollPane, BorderLayout.CENTER);
    }

    private void createButtons() {

        JButton addButton = new JButton("Add Vehicle");
        JButton updateButton = new JButton("Update Vehicle");
        JButton deleteButton = new JButton("Delete Vehicle");
        JButton availabilityButton = new JButton("Change Availability");
        JButton refreshButton = new JButton("Refresh");

        addButton.addActionListener(e -> addVehicle());
        updateButton.addActionListener(e -> updateVehicle());
        deleteButton.addActionListener(e -> deleteVehicle());
        availabilityButton.addActionListener(e -> changeAvailability());
        refreshButton.addActionListener(e -> loadCars());

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 10)
        );
        buttonPanel.setOpaque(false);

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(availabilityButton);
        buttonPanel.add(refreshButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loadCars() {

        tableModel.setRowCount(0);

        try {
            ResultSet rs = carDAO.getAllCars();

            if (rs == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Unable to load vehicles."
                );
                return;
            }

            try {
                while (rs.next()) {

                    Object[] row = {
                            rs.getString("car_id"),
                            rs.getString("brand"),
                            rs.getString("model"),
                            rs.getString("category"),
                            rs.getDouble("price_per_day"),
                            rs.getBoolean("available"),
                            rs.getString("owner_id"),
                            rs.getString("location")
                    };

                    tableModel.addRow(row);
                }
            } finally {
                rs.close();
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error loading vehicles: " + ex.getMessage()
            );
            ex.printStackTrace();
        }
    }

    private void addVehicle() {

        JTextField brandField = new JTextField();
        JTextField modelField = new JTextField();
        JComboBox<String> categoryBox = new JComboBox<>(
                new String[]{"Sedan", "SUV", "Luxury"}
        );
        JTextField priceField = new JTextField();
        JTextField locationField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));

        panel.add(new JLabel("Brand:"));
        panel.add(brandField);

        panel.add(new JLabel("Model:"));
        panel.add(modelField);

        panel.add(new JLabel("Category:"));
        panel.add(categoryBox);

        panel.add(new JLabel("Price Per Day:"));
        panel.add(priceField);

        panel.add(new JLabel("Location:"));
        panel.add(locationField);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Add New Vehicle",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String brand = brandField.getText().trim();
        String model = modelField.getText().trim();
        String category = categoryBox.getSelectedItem().toString();
        String location = locationField.getText().trim();

        if (brand.isEmpty() || model.isEmpty()
                || priceField.getText().trim().isEmpty()
                || location.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields."
            );
            return;
        }

        try {
            double price = Double.parseDouble(priceField.getText().trim());

            if (price <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Price must be greater than zero."
                );
                return;
            }

            String adminId = SessionManager.getCustomerId();

            carDAO.addCar(
                    brand,
                    model,
                    category,
                    price,
                    location,
                    adminId
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Vehicle added successfully."
            );

            loadCars();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid price."
            );
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Unable to add vehicle: " + ex.getMessage()
            );
            ex.printStackTrace();
        }
    }

    private void updateVehicle() {

        int selectedRow = carTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a vehicle to update."
            );
            return;
        }

        String carId = tableModel.getValueAt(selectedRow, 0).toString();

        JTextField brandField = new JTextField(
                tableModel.getValueAt(selectedRow, 1).toString()
        );

        JTextField modelField = new JTextField(
                tableModel.getValueAt(selectedRow, 2).toString()
        );

        JComboBox<String> categoryBox = new JComboBox<>(
                new String[]{"Sedan", "SUV", "Luxury"}
        );

        categoryBox.setSelectedItem(
                tableModel.getValueAt(selectedRow, 3).toString()
        );

        JTextField priceField = new JTextField(
                tableModel.getValueAt(selectedRow, 4).toString()
        );

        JTextField locationField = new JTextField(
                tableModel.getValueAt(selectedRow, 7).toString()
        );

        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));

        panel.add(new JLabel("Brand:"));
        panel.add(brandField);

        panel.add(new JLabel("Model:"));
        panel.add(modelField);

        panel.add(new JLabel("Category:"));
        panel.add(categoryBox);

        panel.add(new JLabel("Price Per Day:"));
        panel.add(priceField);

        panel.add(new JLabel("Location:"));
        panel.add(locationField);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Update Vehicle",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            String brand = brandField.getText().trim();
            String model = modelField.getText().trim();
            String category = categoryBox.getSelectedItem().toString();
            double price = Double.parseDouble(priceField.getText().trim());
            String location = locationField.getText().trim();

            if (brand.isEmpty() || model.isEmpty()
                    || location.isEmpty() || price <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter valid vehicle details."
                );
                return;
            }

            carDAO.updateCar(
                    carId,
                    brand,
                    model,
                    category,
                    price,
                    location
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Vehicle updated successfully."
            );

            loadCars();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid price."
            );
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Unable to update vehicle: " + ex.getMessage()
            );
            ex.printStackTrace();
        }
    }

    private void deleteVehicle() {

        int selectedRow = carTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a vehicle to delete."
            );
            return;
        }

        String carId = tableModel.getValueAt(selectedRow, 0).toString();

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete vehicle " + carId + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            boolean deleted = carDAO.deleteCar(carId);

            if (deleted) {
                JOptionPane.showMessageDialog(
                        this,
                        "Vehicle deleted successfully."
                );
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "This vehicle has rental history and cannot be deleted."
                );
            }

            loadCars();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Unable to delete vehicle: " + ex.getMessage()
            );
            ex.printStackTrace();
        }
    }

    private void changeAvailability() {

        int selectedRow = carTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a vehicle."
            );
            return;
        }

        String carId = tableModel.getValueAt(selectedRow, 0).toString();
        boolean currentStatus = Boolean.parseBoolean(
                tableModel.getValueAt(selectedRow, 5).toString()
        );

        boolean newStatus = !currentStatus;

        try {
            carDAO.updateAvailability(carId, newStatus);

            JOptionPane.showMessageDialog(
                    this,
                    "Vehicle availability updated."
            );

            loadCars();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Unable to change availability: " + ex.getMessage()
            );
            ex.printStackTrace();
        }
    }
}
