
package CarRentalSystem.UI_Layer;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class WelcomeUI extends JFrame {

    private final Color NAVY = new Color(23, 37, 84);
    private final Color BLUE = new Color(37, 99, 235);
    private final Color BACKGROUND = new Color(241, 245, 249);
    private final Color MUTED = new Color(100, 116, 139);

    public WelcomeUI() {

        setTitle("Car Rental System");
        setSize(1050, 720);
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());
        getContentPane().setBackground(BACKGROUND);

        // ===== HEADER =====

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(NAVY);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBorder(new EmptyBorder(55, 20, 55, 20));

        JLabel brandLabel = new JLabel("CAR RENTAL SYSTEM");
        brandLabel.setFont(new Font("Arial", Font.BOLD, 42));
        brandLabel.setForeground(Color.WHITE);
        brandLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel taglineLabel = new JLabel(
                "Your Journey, Our Priority"
        );
        taglineLabel.setFont(new Font("Arial", Font.PLAIN, 23));
        taglineLabel.setForeground(Color.WHITE);
        taglineLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel descriptionLabel = new JLabel(
                "Find the perfect car for your next journey."
        );
        descriptionLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        descriptionLabel.setForeground(new Color(203, 213, 225));
        descriptionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel featuresLabel = new JLabel(
                "Easy Booking  •  Reliable Vehicles  •  Customer Support"
        );
        featuresLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        featuresLabel.setForeground(new Color(203, 213, 225));
        featuresLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(brandLabel);
        headerPanel.add(Box.createVerticalStrut(15));
        headerPanel.add(taglineLabel);
        headerPanel.add(Box.createVerticalStrut(12));
        headerPanel.add(descriptionLabel);
        headerPanel.add(Box.createVerticalStrut(12));
        headerPanel.add(featuresLabel);

        add(headerPanel, BorderLayout.NORTH);


        // ===== CENTER PANEL =====

        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(BACKGROUND);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(new EmptyBorder(45, 30, 35, 30));

        JLabel welcomeLabel = new JLabel("Welcome!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 32));
        welcomeLabel.setForeground(NAVY);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel instructionLabel = new JLabel(
                "Get started with our car rental service."
        );
        instructionLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        instructionLabel.setForeground(MUTED);
        instructionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);


        // ===== CREATE ACCOUNT BUTTON =====

        JButton createAccountButton =
                new JButton("Create Customer Account");

        createAccountButton.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        createAccountButton.setForeground(Color.WHITE);
        createAccountButton.setBackground(BLUE);
        createAccountButton.setFocusPainted(false);
        createAccountButton.setBorderPainted(false);
        createAccountButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        createAccountButton.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        createAccountButton.setMaximumSize(
                new Dimension(380, 55)
        );


        // ===== LOGIN BUTTON =====

        JButton loginButton = new JButton("Login");

        loginButton.setFont(
                new Font("Arial", Font.BOLD, 17)
        );

        loginButton.setForeground(NAVY);
        loginButton.setBackground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        loginButton.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        loginButton.setMaximumSize(
                new Dimension(270, 48)
        );


        // ===== ADD COMPONENTS =====

        centerPanel.add(welcomeLabel);
        centerPanel.add(Box.createVerticalStrut(12));

        centerPanel.add(instructionLabel);
        centerPanel.add(Box.createVerticalStrut(45));

        centerPanel.add(createAccountButton);
        centerPanel.add(Box.createVerticalStrut(20));

        centerPanel.add(loginButton);

        add(centerPanel, BorderLayout.CENTER);


        // ===== FOOTER =====

        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(BACKGROUND);
        footerPanel.setBorder(new EmptyBorder(15, 10, 25, 10));

        JLabel footerLabel = new JLabel(
                "Reliable Cars  •  Easy Rentals  •  Customer Support"
        );

        footerLabel.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        footerLabel.setForeground(MUTED);

        footerPanel.add(footerLabel);

        add(footerPanel, BorderLayout.SOUTH);


        // ===== BUTTON ACTIONS =====

        createAccountButton.addActionListener(e -> {

            new RegisterUI();
            dispose();

        });

        loginButton.addActionListener(e -> {

            new LoginUI();
            dispose();

        });


        setVisible(true);
    }
}
