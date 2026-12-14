
package CarRentalSystem.UI_Layer;

import CarRentalSystem.DAO_Layer.UserDAO;
import CarRentalSystem.Session.SessionManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AdminAccountSettingsPanel extends JPanel {

    private final Color NAVY = new Color(18, 38, 63);
    private final Color ACCENT = new Color(52, 120, 190);
    private final Color BACKGROUND = new Color(245, 247, 250);
    private final Color TEXT = new Color(55, 65, 80);

    private JTextField adminIdField;
    private JTextField nameField;
    private JTextField usernameField;
    private JTextField emailField;
    private JTextField phoneField;

    private final UserDAO userDAO = new UserDAO();

    public AdminAccountSettingsPanel() {

        setLayout(new BorderLayout());
        setBackground(BACKGROUND);
        setBorder(new EmptyBorder(25, 35, 25, 35));

        // ===== HEADING =====

        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(
                new BoxLayout(headingPanel, BoxLayout.Y_AXIS)
        );
        headingPanel.setBackground(BACKGROUND);

        JLabel title = new JLabel("Admin Account Settings");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(NAVY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Manage your administrator account information"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headingPanel.add(title);
        headingPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        headingPanel.add(subtitle);

        add(headingPanel, BorderLayout.NORTH);

        // ===== ACCOUNT CARD =====

        JPanel accountCard = new JPanel(
                new GridLayout(5, 2, 15, 18)
        );

        accountCard.setBackground(Color.WHITE);

        accountCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 230, 235)
                        ),
                        new EmptyBorder(30, 35, 30, 35)
                )
        );

        accountCard.setPreferredSize(new Dimension(650, 310));

        adminIdField = createField();
        nameField = createField();
        usernameField = createField();
        emailField = createField();
        phoneField = createField();

        adminIdField.setEditable(false);

        accountCard.add(createLabel("Admin ID"));
        accountCard.add(adminIdField);

        accountCard.add(createLabel("Full Name"));
        accountCard.add(nameField);

        accountCard.add(createLabel("Username"));
        accountCard.add(usernameField);

        accountCard.add(createLabel("Email Address"));
        accountCard.add(emailField);

        accountCard.add(createLabel("Phone Number"));
        accountCard.add(phoneField);

        // ===== BUTTONS =====

        JButton saveButton = createButton("Save Changes");
        JButton passwordButton = createButton("Change Password");

        saveButton.addActionListener(e -> saveAccount());
        passwordButton.addActionListener(e -> changePassword());

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 20, 20)
        );

        buttonPanel.setBackground(BACKGROUND);
        buttonPanel.add(saveButton);
        buttonPanel.add(passwordButton);

        // ===== CENTER =====

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(BACKGROUND);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(BACKGROUND);

        content.add(accountCard);
        content.add(Box.createRigidArea(new Dimension(0, 20)));
        content.add(buttonPanel);

        centerPanel.add(content);

        add(centerPanel, BorderLayout.CENTER);

        loadAdminProfile();
    }

    // ================= FIELD =================

    private JTextField createField() {

        JTextField field = new JTextField();

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(300, 38));

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 218, 228)
                        ),
                        new EmptyBorder(5, 10, 5, 10)
                )
        );

        field.setBackground(new Color(250, 251, 253));

        return field;
    }

    // ================= LABEL =================

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(TEXT);

        return label;
    }

    // ================= BUTTON =================

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(ACCENT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(180, 42));

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // ================= LOAD ADMIN PROFILE =================

    private void loadAdminProfile() {

        try {

            String adminId = SessionManager.getCustomerId();

            String[] profile = userDAO.getCustomerProfile(adminId);

            if (profile == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Admin account details not found.",
                        "Profile Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            adminIdField.setText(profile[0]);
            nameField.setText(profile[1]);
            usernameField.setText(profile[2]);
            emailField.setText(profile[3]);
            phoneField.setText(profile[4]);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load admin details: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= SAVE ACCOUNT =================

    private void saveAccount() {

        String adminId = SessionManager.getCustomerId();

        String newName = nameField.getText().trim();
        String newUsername = usernameField.getText().trim();
        String newEmail = emailField.getText().trim();
        String newPhone = phoneField.getText().trim();

        if (!newName.matches("[\\p{L}][\\p{L} .'-]{1,49}")) {

            showValidationError("Please enter a valid full name.");
            return;
        }

        if (!newUsername.matches("[a-zA-Z0-9_]{4,20}")) {

            showValidationError(
                    "Username must contain 4-20 letters, numbers or underscores."
            );
            return;
        }

        if (!newEmail.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        )) {

            showValidationError("Please enter a valid email address.");
            return;
        }

        if (!newPhone.matches("[0-9]{10}")) {

            showValidationError(
                    "Phone number must contain exactly 10 digits."
            );
            return;
        }

        try {

            // Update username only if it has changed
            String oldUsername = SessionManager.getUsername();

            if (!newUsername.equals(oldUsername)) {

                boolean usernameUpdated =
                        userDAO.updateAdminUsername(
                                adminId,
                                newUsername
                        );

                if (!usernameUpdated) {
                    showError("Username update failed.");
                    return;
                }
            }

            // Update name, email and phone
            boolean profileUpdated = userDAO.updateProfile(
                    adminId,
                    newName,
                    newEmail,
                    newPhone
            );

            if (!profileUpdated) {

                showError(
                        "Account details could not be updated."
                );

                return;
            }

            // Update current session
            SessionManager.startSession(
                    adminId,
                    newName,
                    newUsername,
                    newEmail,
                    "ADMIN"
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Admin account updated successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadAdminProfile();

        } catch (IllegalArgumentException e) {

            showError(e.getMessage());

        } catch (Exception e) {

            e.printStackTrace();
            showError("Unable to update admin account: " + e.getMessage());
        }
    }

    // ================= CHANGE PASSWORD =================

    private void changePassword() {

        JPasswordField currentField = new JPasswordField(18);
        JPasswordField newField = new JPasswordField(18);
        JPasswordField confirmField = new JPasswordField(18);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 12));

        panel.add(new JLabel("Current Password"));
        panel.add(currentField);

        panel.add(new JLabel("New Password"));
        panel.add(newField);

        panel.add(new JLabel("Confirm Password"));
        panel.add(confirmField);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Change Admin Password",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String currentPassword =
                new String(currentField.getPassword());

        String newPassword =
                new String(newField.getPassword());

        String confirmPassword =
                new String(confirmField.getPassword());

        if (currentPassword.isEmpty()
                || newPassword.isEmpty()
                || confirmPassword.isEmpty()) {

            showValidationError("Please fill in all password fields.");
            return;
        }

        if (newPassword.length() < 8) {

            showValidationError(
                    "New password must contain at least 8 characters."
            );
            return;
        }

        if (!newPassword.equals(confirmPassword)) {

            showValidationError(
                    "New password and confirmation do not match."
            );
            return;
        }

        String adminId = SessionManager.getCustomerId();

        if (!userDAO.verifyCurrentPassword(
                adminId,
                currentPassword
        )) {

            showError("Current password is incorrect.");
            return;
        }

        boolean updated = userDAO.changePassword(
                adminId,
                newPassword
        );

        if (updated) {

            JOptionPane.showMessageDialog(
                    this,
                    "Admin password changed successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            showError("Unable to change admin password.");
        }
    }

    // ================= MESSAGES =================

    private void showValidationError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Validation Error",
                JOptionPane.WARNING_MESSAGE
        );
    }

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

