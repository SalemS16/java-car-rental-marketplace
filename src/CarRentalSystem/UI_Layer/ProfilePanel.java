
package CarRentalSystem.UI_Layer;

import CarRentalSystem.DAO_Layer.UserDAO;
import CarRentalSystem.Session.SessionManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ProfilePanel extends JPanel {

    private final Color NAVY = new Color(18, 38, 63);
    private final Color ACCENT = new Color(52, 120, 190);
    private final Color BACKGROUND = new Color(245, 247, 250);
    private final Color TEXT = new Color(55, 65, 80);

    private JTextField customerIdField;
    private JTextField nameField;
    private JTextField usernameField;
    private JTextField emailField;
    private JTextField phoneField;

    private final UserDAO userDAO = new UserDAO();

    public ProfilePanel() {

        setLayout(new BorderLayout());
        setBackground(BACKGROUND);
        setBorder(new EmptyBorder(25, 35, 25, 35));

        // ===== TITLE =====
        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.setBackground(BACKGROUND);

        JLabel title = new JLabel("My Profile");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(NAVY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "View and manage your account information"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headingPanel.add(title);
        headingPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        headingPanel.add(subtitle);

        add(headingPanel, BorderLayout.NORTH);

        // ===== PROFILE CARD =====
        JPanel profileCard = new JPanel(new GridLayout(5, 2, 15, 18));
        profileCard.setBackground(Color.WHITE);
        profileCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 230, 235)
                        ),
                        new EmptyBorder(30, 35, 30, 35)
                )
        );

        profileCard.setPreferredSize(new Dimension(650, 310));

        customerIdField = createField();
        nameField = createField();
        usernameField = createField();
        emailField = createField();
        phoneField = createField();

        customerIdField.setEditable(false);
        usernameField.setEditable(false);

        profileCard.add(createLabel("Customer ID"));
        profileCard.add(customerIdField);

        profileCard.add(createLabel("Full Name"));
        profileCard.add(nameField);

        profileCard.add(createLabel("Username"));
        profileCard.add(usernameField);

        profileCard.add(createLabel("Email Address"));
        profileCard.add(emailField);

        profileCard.add(createLabel("Phone Number"));
        profileCard.add(phoneField);

        // ===== BUTTONS =====
        JButton saveButton = createButton("Save Changes");
        JButton passwordButton = createButton("Change Password");

        saveButton.addActionListener(e -> saveProfile());
        passwordButton.addActionListener(e -> changePassword());

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 20, 20)
        );
        buttonPanel.setBackground(BACKGROUND);

        buttonPanel.add(saveButton);
        buttonPanel.add(passwordButton);

        // ===== CENTER CONTENT =====
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(BACKGROUND);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(BACKGROUND);

        content.add(profileCard);
        content.add(Box.createRigidArea(new Dimension(0, 20)));
        content.add(buttonPanel);

        centerPanel.add(content);

        add(centerPanel, BorderLayout.CENTER);

        // ===== LOAD PROFILE =====
        loadProfile();
    }

    // ================= CREATE FIELD =================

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

    // ================= CREATE LABEL =================

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(TEXT);

        return label;
    }

    // ================= CREATE BUTTON =================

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

    // ================= LOAD PROFILE =================

    private void loadProfile() {

        try {

            String customerId = SessionManager.getCustomerId();

            String[] profile = userDAO.getCustomerProfile(customerId);

            if (profile == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Customer profile not found.",
                        "Profile Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            customerIdField.setText(profile[0]);
            nameField.setText(profile[1]);
            usernameField.setText(profile[2]);
            emailField.setText(profile[3]);
            phoneField.setText(profile[4]);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load profile: " + e.getMessage(),
                    "Profile Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= SAVE PROFILE =================

    private void saveProfile() {

        String customerId = SessionManager.getCustomerId();

        String newName = nameField.getText().trim();
        String newEmail = emailField.getText().trim();
        String newPhone = phoneField.getText().trim();

        if (!newName.matches("[\\p{L}][\\p{L} .'-]{1,49}")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid full name.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (!newEmail.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        )) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid email address.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (!newPhone.matches("[0-9]{10}")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Phone number must contain exactly 10 digits.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            boolean updated = userDAO.updateProfile(
                    customerId,
                    newName,
                    newEmail,
                    newPhone
            );

            if (updated) {

                // Update session information
                SessionManager.startSession(
                        customerId,
                        newName,
                        SessionManager.getUsername(),
                        newEmail,
                        SessionManager.getRole()
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Your profile has been updated successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadProfile();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Profile update failed. Please check your details.",
                        "Update Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to update profile: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= CHANGE PASSWORD =================

    private void changePassword() {

        JPasswordField currentPasswordField = new JPasswordField(18);
        JPasswordField newPasswordField = new JPasswordField(18);
        JPasswordField confirmPasswordField = new JPasswordField(18);

        JPanel passwordPanel = new JPanel(
                new GridLayout(3, 2, 10, 12)
        );

        passwordPanel.add(new JLabel("Current Password"));
        passwordPanel.add(currentPasswordField);

        passwordPanel.add(new JLabel("New Password"));
        passwordPanel.add(newPasswordField);

        passwordPanel.add(new JLabel("Confirm Password"));
        passwordPanel.add(confirmPasswordField);

        int result = JOptionPane.showConfirmDialog(
                this,
                passwordPanel,
                "Change Password",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String currentPassword =
                new String(currentPasswordField.getPassword());

        String newPassword =
                new String(newPasswordField.getPassword());

        String confirmPassword =
                new String(confirmPasswordField.getPassword());

        if (currentPassword.isEmpty()
                || newPassword.isEmpty()
                || confirmPassword.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all password fields.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (newPassword.length() < 8) {

            JOptionPane.showMessageDialog(
                    this,
                    "New password must contain at least 8 characters.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (!newPassword.equals(confirmPassword)) {

            JOptionPane.showMessageDialog(
                    this,
                    "New password and confirmation do not match.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String customerId = SessionManager.getCustomerId();

        if (!userDAO.verifyCurrentPassword(
                customerId,
                currentPassword
        )) {

            JOptionPane.showMessageDialog(
                    this,
                    "Current password is incorrect.",
                    "Password Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        boolean updated = userDAO.changePassword(
                customerId,
                newPassword
        );

        if (updated) {

            JOptionPane.showMessageDialog(
                    this,
                    "Password changed successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to change password.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
