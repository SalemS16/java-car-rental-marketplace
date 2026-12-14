
package CarRentalSystem.UI_Layer;

import CarRentalSystem.DAO_Layer.UserDAO;
import CarRentalSystem.Session.SessionManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class LoginUI extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private final Color NAVY = new Color(23, 37, 84);
    private final Color BLUE = new Color(37, 99, 235);
    private final Color BACKGROUND = new Color(241, 245, 249);
    private final Color TEXT = new Color(30, 41, 59);
    private final Color MUTED = new Color(100, 116, 139);

    public LoginUI() {

        setTitle("Login - Car Rental System");
        setSize(760, 700);
        setMinimumSize(new Dimension(650, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(BACKGROUND);

        // ===== HEADER =====

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(NAVY);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBorder(new EmptyBorder(35, 20, 35, 20));

        JLabel logo = new JLabel("CAR RENTAL SYSTEM");
        logo.setFont(new Font("Arial", Font.BOLD, 28));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel headerSubtitle = new JLabel(
                "Your Journey, Our Priority"
        );
        headerSubtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        headerSubtitle.setForeground(new Color(203, 213, 225));
        headerSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(logo);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(headerSubtitle);

        add(headerPanel, BorderLayout.NORTH);


        // ===== MAIN BACKGROUND =====

        JPanel backgroundPanel = new JPanel(new GridBagLayout());
        backgroundPanel.setBackground(BACKGROUND);
        backgroundPanel.setBorder(new EmptyBorder(25, 20, 25, 20));


        // ===== LOGIN CARD =====

        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));

        cardPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(226, 232, 240), 1, true
                        ),
                        new EmptyBorder(35, 45, 30, 45)
                )
        );


        // ===== TITLE =====

        JLabel title = new JLabel("Welcome Back!");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(NAVY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Login to continue your journey."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        cardPanel.add(title);
        cardPanel.add(Box.createVerticalStrut(10));
        cardPanel.add(subtitle);
        cardPanel.add(Box.createVerticalStrut(35));


        // ===== USERNAME FIELD =====

        usernameField = new JTextField();

        cardPanel.add(
                createField("Username or Email", usernameField)
        );

        cardPanel.add(Box.createVerticalStrut(22));


        // ===== PASSWORD FIELD =====

        passwordField = new JPasswordField();

        cardPanel.add(
                createField("Password", passwordField)
        );

        cardPanel.add(Box.createVerticalStrut(28));


        // ===== LOGIN BUTTON =====

        JButton loginBtn = new JButton("Login");

        loginBtn.setFont(new Font("Arial", Font.BOLD, 16));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setBackground(BLUE);
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        loginBtn.setPreferredSize(new Dimension(400, 46));

        cardPanel.add(loginBtn);

        cardPanel.add(Box.createVerticalStrut(20));


        // ===== FORGOT PASSWORD AND USERNAME =====

        JPanel recoveryPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 0)
        );

        recoveryPanel.setBackground(Color.WHITE);
        recoveryPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton forgotPasswordBtn = new JButton("Forgot Password?");

        JButton forgotUsernameBtn = new JButton("Forgot Username?");

        styleLinkButton(forgotPasswordBtn);
        styleLinkButton(forgotUsernameBtn);

        recoveryPanel.add(forgotPasswordBtn);

        JLabel separator = new JLabel("|");
        separator.setForeground(MUTED);

        recoveryPanel.add(separator);
        recoveryPanel.add(forgotUsernameBtn);

        cardPanel.add(recoveryPanel);

        cardPanel.add(Box.createVerticalStrut(12));


        // ===== CREATE ACCOUNT LINK =====

        JPanel registerPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 5, 0)
        );

        registerPanel.setBackground(Color.WHITE);
        registerPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel registerText = new JLabel(
                "Don't have an account?"
        );

        registerText.setFont(new Font("Arial", Font.PLAIN, 13));
        registerText.setForeground(MUTED);

        JButton registerBtn = new JButton("Create Account");

        styleLinkButton(registerBtn);

        registerPanel.add(registerText);
        registerPanel.add(registerBtn);

        cardPanel.add(registerPanel);

        cardPanel.add(Box.createVerticalStrut(8));


        // ===== BACK BUTTON =====

        JButton backBtn = new JButton("← Back to Welcome");

        backBtn.setFont(new Font("Arial", Font.PLAIN, 13));
        backBtn.setForeground(NAVY);
        backBtn.setBorderPainted(false);
        backBtn.setContentAreaFilled(false);
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        cardPanel.add(backBtn);


        // ===== CARD POSITION =====

        backgroundPanel.add(cardPanel);

        add(backgroundPanel, BorderLayout.CENTER);


        // ===== FOOTER =====

        JLabel footer = new JLabel(
                "© Car Rental System | Secure Customer & Admin Login"
        );

        footer.setFont(new Font("Arial", Font.PLAIN, 11));
        footer.setForeground(MUTED);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setBorder(new EmptyBorder(10, 10, 15, 10));

        add(footer, BorderLayout.SOUTH);


        // ===== BUTTON ACTIONS =====

        loginBtn.addActionListener(e -> loginUser());

        backBtn.addActionListener(e -> {
            new WelcomeUI();
            dispose();
        });

        registerBtn.addActionListener(e -> {
            new RegisterUI();
            dispose();
        });


        // ===== FORGOT PASSWORD =====

        forgotPasswordBtn.addActionListener(e -> {

            String usernameOrEmail = JOptionPane.showInputDialog(
                    this,
                    "Enter Username or Email"
            );

            if (usernameOrEmail == null ||
                    usernameOrEmail.trim().isEmpty()) {
                return;
            }

            String newPassword = JOptionPane.showInputDialog(
                    this,
                    "Enter New Password"
            );

            if (newPassword == null ||
                    newPassword.trim().isEmpty()) {
                return;
            }

            if (newPassword.length() < 8) {
                JOptionPane.showMessageDialog(
                        this,
                        "Password must contain at least 8 characters."
                );
                return;
            }

            UserDAO dao = new UserDAO();

            boolean updated = dao.updatePassword(
                    usernameOrEmail.trim(),
                    newPassword
            );

            if (updated) {

                JOptionPane.showMessageDialog(
                        this,
                        "Password Updated Successfully"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Account Not Found"
                );
            }
        });


        // ===== FORGOT USERNAME =====

        forgotUsernameBtn.addActionListener(e -> {

            String email = JOptionPane.showInputDialog(
                    this,
                    "Enter Registered Email"
            );

            if (email == null || email.trim().isEmpty()) {
                return;
            }

            UserDAO dao = new UserDAO();

            String username = dao.getUsernameByEmail(
                    email.trim()
            );

            if (username != null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Your Username is: " + username
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "No account found"
                );
            }
        });


        setVisible(true);
    }


    // ===== CREATE FORM FIELD =====

    private JPanel createField(String labelText, JTextField field) {

        JPanel panel = new JPanel(new BorderLayout(0, 7));

        panel.setBackground(Color.WHITE);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 75));

        JLabel label = new JLabel(labelText);

        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(TEXT);

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(400, 42));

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


    // ===== STYLE LINK BUTTON =====

    private void styleLinkButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(BLUE);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }


    // ===== LOGIN USER =====

    private void loginUser() {

        try {

            String usernameOrEmail =
                    usernameField.getText().trim();

            String password =
                    String.valueOf(passwordField.getPassword());

            if (usernameOrEmail.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields",
                        "Validation Error",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            UserDAO dao = new UserDAO();

            boolean isValid =
                    dao.loginUser(usernameOrEmail, password);

            if (!isValid) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid username/email or password",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            String[] userData =
                    dao.getUserDetails(usernameOrEmail);

            if (userData == null || userData.length < 5) {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to retrieve user details."
                );

                return;
            }

            String role = userData[4];

            SessionManager.startSession(
                    userData[0],
                    userData[1],
                    userData[2],
                    userData[3],
                    role
            );

            if ("ADMIN".equalsIgnoreCase(role)) {

                new AdminDashboardUI();

            } else if ("CUSTOMER".equalsIgnoreCase(role)) {

                new MainHomeUI();

            } else {

                SessionManager.clearSession();

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid user role."
                );

                return;
            }

            dispose();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login failed: " + e.getMessage(),
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

}
