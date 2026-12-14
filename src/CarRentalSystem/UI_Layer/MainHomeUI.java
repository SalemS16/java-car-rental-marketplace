
package CarRentalSystem.UI_Layer;

import CarRentalSystem.Session.SessionManager;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class MainHomeUI extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;

    private JLabel pageTitle;

    private Map<String, JPanel> loadedPanels = new HashMap<>();
    private Map<String, JButton> navigationButtons = new HashMap<>();

    private String currentPage = "Home";

    // ===== THEME COLORS =====
    private final Color NAVY = new Color(18, 38, 63);
    private final Color NAVY_LIGHT = new Color(32, 57, 85);
    private final Color ACCENT = new Color(52, 120, 190);
    private final Color LOGOUT_COLOR = new Color(170, 55, 65);
    private final Color BACKGROUND = new Color(245, 247, 250);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(55, 65, 80);

    public MainHomeUI() {

        setTitle("Car Rental System - Customer Dashboard");
        setSize(1200, 750);
        setMinimumSize(new Dimension(950, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // ===== CONTENT PANEL =====
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(BACKGROUND);

        // ===== SIDEBAR =====
        createSidebar();

        // ===== TOP BAR =====
        createTopBar();

        // ===== MAIN CONTENT =====
        add(contentPanel, BorderLayout.CENTER);

        showPage("Home");

        setVisible(true);
    }

    // ================= SIDEBAR =================

    private void createSidebar() {

        JPanel sidebar = new JPanel(new BorderLayout());

        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setBackground(NAVY);

        // ===== TOP SECTION =====

        JPanel topSection = new JPanel();
        topSection.setLayout(new BoxLayout(topSection, BoxLayout.Y_AXIS));
        topSection.setBackground(NAVY);

        JLabel brand = new JLabel("CAR RENTAL");
        brand.setFont(new Font("Arial", Font.BOLD, 24));
        brand.setForeground(WHITE);
        brand.setAlignmentX(Component.CENTER_ALIGNMENT);
        brand.setBorder(
                BorderFactory.createEmptyBorder(30, 10, 5, 10)
        );

        JLabel brandSubtitle = new JLabel("CUSTOMER PORTAL");
        brandSubtitle.setFont(new Font("Arial", Font.PLAIN, 11));
        brandSubtitle.setForeground(new Color(190, 205, 220));
        brandSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        topSection.add(brand);
        topSection.add(brandSubtitle);
        topSection.add(Box.createRigidArea(new Dimension(0, 35)));

        // ===== NAVIGATION SECTION =====

        JPanel navigationPanel = new JPanel();
        navigationPanel.setLayout(
                new BoxLayout(navigationPanel, BoxLayout.Y_AXIS)
        );
        navigationPanel.setBackground(NAVY);
        navigationPanel.setBorder(
                BorderFactory.createEmptyBorder(0, 10, 0, 10)
        );

        String[] menuItems = {
                "Home",
                "Rent a Car",
                "Return Car",
                "My Rentals",
                "Profile",
                "About"
        };

        for (String item : menuItems) {

            JButton button = createNavigationButton(item);

            navigationButtons.put(item, button);

            navigationPanel.add(button);
            navigationPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        }

        topSection.add(navigationPanel);

        sidebar.add(topSection, BorderLayout.NORTH);

        // ===== LOGOUT BOTTOM SECTION =====

        JPanel logoutSection = new JPanel(new BorderLayout());
        logoutSection.setBackground(NAVY);

        logoutSection.setBorder(
                BorderFactory.createEmptyBorder(12, 12, 22, 12)
        );

        JButton logoutButton = new JButton("Logout");

        logoutButton.setFont(new Font("Arial", Font.BOLD, 16));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setBackground(LOGOUT_COLOR);

        logoutButton.setFocusPainted(false);
        logoutButton.setBorderPainted(false);
        logoutButton.setOpaque(true);

        logoutButton.setPreferredSize(new Dimension(205, 48));
        logoutButton.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        logoutButton.addActionListener(e -> logout());

        logoutButton.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                logoutButton.setBackground(new Color(145, 40, 50));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                logoutButton.setBackground(LOGOUT_COLOR);
            }
        });

        logoutSection.add(logoutButton, BorderLayout.CENTER);

        sidebar.add(logoutSection, BorderLayout.SOUTH);

        add(sidebar, BorderLayout.WEST);
    }

    // ================= NAVIGATION BUTTON =================

    private JButton createNavigationButton(String item) {

        JButton button = new JButton(item);

        button.setPreferredSize(new Dimension(205, 46));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));

        button.setHorizontalAlignment(SwingConstants.LEFT);

        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setForeground(WHITE);
        button.setBackground(NAVY);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setBorder(
                BorderFactory.createEmptyBorder(0, 20, 0, 10)
        );

        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        button.addActionListener(e -> showPage(item));

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {

                if (!item.equals(currentPage)) {
                    button.setBackground(NAVY_LIGHT);
                }
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {

                if (!item.equals(currentPage)) {
                    button.setBackground(NAVY);
                }
            }
        });

        return button;
    }

    // ================= TOP BAR =================

    private void createTopBar() {

        JPanel topBar = new JPanel(new BorderLayout());

        topBar.setBackground(WHITE);
        topBar.setPreferredSize(new Dimension(0, 70));

        topBar.setBorder(
                BorderFactory.createMatteBorder(
                        0, 0, 1, 0,
                        new Color(225, 230, 235)
                )
        );

        pageTitle = new JLabel("Home");

        pageTitle.setFont(new Font("Arial", Font.BOLD, 22));
        pageTitle.setForeground(NAVY);

        pageTitle.setBorder(
                BorderFactory.createEmptyBorder(0, 25, 0, 10)
        );

        JLabel customerLabel = new JLabel(
                "Welcome, " + SessionManager.getCustomerName() + "   "
        );

        customerLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        customerLabel.setForeground(TEXT);

        JButton refreshButton = new JButton("Refresh");

        refreshButton.setFont(new Font("Arial", Font.BOLD, 13));
        refreshButton.setForeground(WHITE);
        refreshButton.setBackground(ACCENT);
        refreshButton.setFocusPainted(false);
        refreshButton.setBorderPainted(false);

        refreshButton.setPreferredSize(new Dimension(100, 35));

        refreshButton.addActionListener(e -> refreshCurrentPage());

        JPanel rightPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 15, 17)
        );

        rightPanel.setBackground(WHITE);
        rightPanel.add(customerLabel);
        rightPanel.add(refreshButton);

        topBar.add(pageTitle, BorderLayout.WEST);
        topBar.add(rightPanel, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);
    }

    // ================= SHOW PAGE =================

    private void showPage(String page) {

        currentPage = page;

        if (!loadedPanels.containsKey(page)) {

            JPanel panel = createPagePanel(page);

            if (panel == null) {
                return;
            }

            loadedPanels.put(page, panel);
            contentPanel.add(panel, page);
        }

        cardLayout.show(contentPanel, page);

        pageTitle.setText(page);

        updateNavigationStyle();

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ================= CREATE PAGE PANEL =================

    private JPanel createPagePanel(String page) {

        switch (page) {

            case "Home":
                return createHomePanel();

            case "Rent a Car":
                return new RentCarPanel();

            case "Return Car":
                return new ReturnCarUI();

            case "My Rentals":
                return new MyRentalsPanel();

            case "Profile":
                return new ProfilePanel();

            case "About":
                return new AboutPanel();

            default:
                return null;
        }
    }

    // ================= REFRESH CURRENT PAGE =================

    private void refreshCurrentPage() {

        JPanel newPanel = createPagePanel(currentPage);

        if (newPanel == null) {
            return;
        }

        JPanel oldPanel = loadedPanels.get(currentPage);

        if (oldPanel != null) {
            contentPanel.remove(oldPanel);
        }

        loadedPanels.put(currentPage, newPanel);

        contentPanel.add(newPanel, currentPage);

        cardLayout.show(contentPanel, currentPage);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ================= UPDATE NAVIGATION STYLE =================

    private void updateNavigationStyle() {

        for (Map.Entry<String, JButton> entry :
                navigationButtons.entrySet()) {

            JButton button = entry.getValue();

            if (entry.getKey().equals(currentPage)) {

                button.setBackground(ACCENT);
                button.setForeground(WHITE);

            } else {

                button.setBackground(NAVY);
                button.setForeground(WHITE);
            }
        }
    }

    // ================= HOME PANEL =================

    private JPanel createHomePanel() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BACKGROUND);

        JPanel welcomeCard = new JPanel();

        welcomeCard.setLayout(
                new BoxLayout(welcomeCard, BoxLayout.Y_AXIS)
        );

        welcomeCard.setBackground(WHITE);

        welcomeCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 230, 235)
                        ),
                        BorderFactory.createEmptyBorder(
                                45, 55, 45, 55
                        )
                )
        );

        welcomeCard.setPreferredSize(new Dimension(650, 330));

        JLabel welcome = new JLabel(
                "Welcome, " + SessionManager.getCustomerName()
        );

        welcome.setFont(new Font("Arial", Font.BOLD, 30));
        welcome.setForeground(NAVY);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Your Journey, Our Priority"
        );

        subtitle.setFont(new Font("Arial", Font.BOLD, 20));
        subtitle.setForeground(ACCENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel description = new JLabel(
                "Find the perfect car for your next journey."
        );

        description.setFont(new Font("Arial", Font.PLAIN, 16));
        description.setForeground(TEXT);
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel features = new JLabel(
                "Reliable Vehicles  |  Easy Booking  |  Customer Support"
        );

        features.setFont(new Font("Arial", Font.PLAIN, 13));
        features.setForeground(Color.GRAY);
        features.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton rentButton = new JButton("Explore Available Cars");

        rentButton.setFont(new Font("Arial", Font.BOLD, 15));
        rentButton.setForeground(WHITE);
        rentButton.setBackground(ACCENT);
        rentButton.setFocusPainted(false);
        rentButton.setBorderPainted(false);

        rentButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        rentButton.setPreferredSize(new Dimension(220, 45));
        rentButton.setMaximumSize(new Dimension(220, 45));

        rentButton.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        rentButton.addActionListener(e -> showPage("Rent a Car"));

        welcomeCard.add(Box.createVerticalGlue());
        welcomeCard.add(welcome);

        welcomeCard.add(Box.createRigidArea(new Dimension(0, 20)));
        welcomeCard.add(subtitle);

        welcomeCard.add(Box.createRigidArea(new Dimension(0, 15)));
        welcomeCard.add(description);

        welcomeCard.add(Box.createRigidArea(new Dimension(0, 12)));
        welcomeCard.add(features);

        welcomeCard.add(Box.createRigidArea(new Dimension(0, 30)));
        welcomeCard.add(rentButton);

        welcomeCard.add(Box.createVerticalGlue());

        panel.add(welcomeCard);

        return panel;
    }

    // ================= LOGOUT =================

    private void logout() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {

            SessionManager.clearSession();

            dispose();

            new WelcomeUI();
        }
    }
}
