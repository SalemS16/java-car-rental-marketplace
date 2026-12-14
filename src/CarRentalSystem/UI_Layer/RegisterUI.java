
package CarRentalSystem.UI_Layer;

import CarRentalSystem.DAO_Layer.UserDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class RegisterUI extends JFrame {

    private JTextField nameField;
    private JTextField usernameField;
    private JTextField emailField;
    private JTextField phoneField;

    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    private final Color NAVY = new Color(23, 37, 84);
    private final Color BLUE = new Color(37, 99, 235);
    private final Color BACKGROUND = new Color(241, 245, 249);
    private final Color TEXT = new Color(30, 41, 59);
    private final Color MUTED = new Color(100, 116, 139);

    public RegisterUI() {

        setTitle("Customer Registration - Car Rental System");
        setSize(760, 850);
        setMinimumSize(new Dimension(650, 750));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(BACKGROUND);

        // ===== HEADER =====

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(NAVY);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel logo = new JLabel("CAR RENTAL SYSTEM");
        logo.setFont(new Font("Arial", Font.BOLD, 25));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel headerSubtitle = new JLabel(
                "Your Journey, Our Priority"
        );
        headerSubtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        headerSubtitle.setForeground(new Color(203, 213, 225));
        headerSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(logo);
        headerPanel.add(Box.createVerticalStrut(6));
        headerPanel.add(headerSubtitle);

        add(headerPanel, BorderLayout.NORTH);


        // ===== MAIN BACKGROUND =====

        JPanel backgroundPanel = new JPanel(new GridBagLayout());
        backgroundPanel.setBackground(BACKGROUND);
        backgroundPanel.setBorder(new EmptyBorder(15, 20, 15, 20));


        // ===== REGISTRATION CARD =====

        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));

        cardPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(226, 232, 240), 1, true
                        ),
                        new EmptyBorder(22, 40, 20, 40)
                )
        );

        // No fixed preferred height: card uses its actual content size.


        // ===== TITLE =====

        JLabel title = new JLabel("Create Your Account");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(NAVY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Join us and find the perfect car for your next journey."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        cardPanel.add(title);
        cardPanel.add(Box.createVerticalStrut(7));
        cardPanel.add(subtitle);
        cardPanel.add(Box.createVerticalStrut(17));


        // ===== FORM FIELDS =====

        nameField = new JTextField();
        usernameField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();

        passwordField = new JPasswordField();
        confirmPasswordField = new JPasswordField();

        cardPanel.add(createField("Full Name", nameField));
        cardPanel.add(Box.createVerticalStrut(8));

        cardPanel.add(createField("Username", usernameField));
        cardPanel.add(Box.createVerticalStrut(8));

        cardPanel.add(createField("Email Address", emailField));
        cardPanel.add(Box.createVerticalStrut(8));

        cardPanel.add(createField("Phone Number", phoneField));
        cardPanel.add(Box.createVerticalStrut(8));

        cardPanel.add(createField("Password", passwordField));
        cardPanel.add(Box.createVerticalStrut(8));

        cardPanel.add(createField("Confirm Password", confirmPasswordField));

        cardPanel.add(Box.createVerticalStrut(16));


        // ===== CREATE ACCOUNT BUTTON =====

        JButton createBtn = new JButton("Create Customer Account");

        createBtn.setFont(new Font("Arial", Font.BOLD, 15));
        createBtn.setForeground(Color.WHITE);
        createBtn.setBackground(BLUE);
        createBtn.setFocusPainted(false);
        createBtn.setBorderPainted(false);
        createBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        createBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        createBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 43));
        createBtn.setPreferredSize(new Dimension(400, 43));

        cardPanel.add(createBtn);
        cardPanel.add(Box.createVerticalStrut(8));


        // ===== LOGIN LINK =====

        JPanel loginPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 5, 0)
        );

        loginPanel.setBackground(Color.WHITE);
        loginPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel loginText = new JLabel("Already have an account?");
        loginText.setFont(new Font("Arial", Font.PLAIN, 13));
        loginText.setForeground(MUTED);

        JButton loginBtn = new JButton("Login");

        loginBtn.setFont(new Font("Arial", Font.BOLD, 13));
        loginBtn.setForeground(BLUE);
        loginBtn.setBorderPainted(false);
        loginBtn.setContentAreaFilled(false);
        loginBtn.setFocusPainted(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        loginPanel.add(loginText);
        loginPanel.add(loginBtn);

        cardPanel.add(loginPanel);
        cardPanel.add(Box.createVerticalStrut(5));


        // ===== BACK TO WELCOME BUTTON =====

        JButton backButton = new JButton("← Back to Welcome");

        backButton.setFont(new Font("Arial", Font.PLAIN, 13));
        backButton.setForeground(NAVY);
        backButton.setBorderPainted(false);
        backButton.setContentAreaFilled(false);
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        cardPanel.add(backButton);


        // ===== CARD POSITION =====

        backgroundPanel.add(cardPanel);
        add(backgroundPanel, BorderLayout.CENTER);


        // ===== FOOTER =====

        JLabel footer = new JLabel(
                "© Car Rental System | Customer Registration"
        );

        footer.setFont(new Font("Arial", Font.PLAIN, 11));
        footer.setForeground(MUTED);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setBorder(new EmptyBorder(8, 10, 10, 10));

        add(footer, BorderLayout.SOUTH);


        // ===== BUTTON ACTIONS =====

        createBtn.addActionListener(e -> registerUser());

        loginBtn.addActionListener(e -> {
            new LoginUI();
            dispose();
        });

        backButton.addActionListener(e -> {
            new WelcomeUI();
            dispose();
        });

        setVisible(true);
    }


    // ===== CREATE FORM FIELD =====

    private JPanel createField(String labelText, JTextField field) {

        JPanel panel = new JPanel(new BorderLayout(0, 4));
        panel.setBackground(Color.WHITE);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 59));

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(TEXT);

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(400, 34));

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(203, 213, 225), 1, true
                        ),
                        new EmptyBorder(5, 10, 5, 10)
                )
        );

        panel.add(label, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);

        return panel;
    }


    // ===== REGISTER CUSTOMER =====

    private void registerUser() {

        try {

            String fullName = nameField.getText().trim();
            String username = usernameField.getText().trim();
            String email = emailField.getText().trim().toLowerCase();
            String phone = phoneField.getText().trim();

            String password =
                    String.valueOf(passwordField.getPassword());

            String confirmPassword =
                    String.valueOf(confirmPasswordField.getPassword());


            // EMPTY FIELD VALIDATION

            if (fullName.isEmpty()
                    || username.isEmpty()
                    || email.isEmpty()
                    || phone.isEmpty()
                    || password.isEmpty()
                    || confirmPassword.isEmpty()) {

                showWarning("Please fill all fields.");
                return;
            }


            // NAME VALIDATION

            if (!fullName.matches("[\\p{L}][\\p{L} .'-]{1,49}")) {

                showWarning("Please enter a valid full name.");
                return;
            }


            // USERNAME VALIDATION

            if (!username.matches("[a-zA-Z0-9_]{4,20}")) {

                showWarning(
                        "Username must contain 4-20 characters.\n" +
                                "Only letters, numbers and underscore are allowed."
                );

                return;
            }


            // EMAIL VALIDATION

            if (!email.matches(
                    "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

                showWarning("Please enter a valid email address.");
                return;
            }


            // PHONE VALIDATION

            if (!phone.matches("[0-9]{10}")) {

                showWarning(
                        "Phone number must contain exactly 10 digits."
                );

                return;
            }


            // PASSWORD VALIDATION

            if (password.length() < 8) {

                showWarning(
                        "Password must contain at least 8 characters."
                );

                return;
            }


            // CONFIRM PASSWORD

            if (!password.equals(confirmPassword)) {

                showWarning("Passwords do not match.");
                return;
            }


            // DATABASE REGISTRATION

            UserDAO dao = new UserDAO();

            dao.registerUser(
                    fullName,
                    username,
                    email,
                    phone,
                    password
            );


            // SUCCESS MESSAGE

            JOptionPane.showMessageDialog(
                    this,
                    "Your customer account has been created successfully!",
                    "Registration Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

            new LoginUI();
            dispose();

        } catch (IllegalArgumentException e) {

            showWarning(e.getMessage());

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Registration failed due to a database error.\n" +
                            "Please try again.",
                    "Registration Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ===== WARNING MESSAGE =====

    private void showWarning(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Validation Error",
                JOptionPane.WARNING_MESSAGE
        );
    }

}
