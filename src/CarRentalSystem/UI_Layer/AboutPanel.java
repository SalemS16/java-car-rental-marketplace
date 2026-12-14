
package CarRentalSystem.UI_Layer;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AboutPanel extends JPanel {

    private final Color NAVY = new Color(18, 38, 63);
    private final Color ACCENT = new Color(52, 120, 190);
    private final Color BACKGROUND = new Color(245, 247, 250);
    private final Color TEXT = new Color(55, 65, 80);

    public AboutPanel() {

        setLayout(new GridBagLayout());
        setBackground(BACKGROUND);

        JPanel mainCard = new JPanel();
        mainCard.setLayout(new BoxLayout(mainCard, BoxLayout.Y_AXIS));
        mainCard.setBackground(Color.WHITE);
        mainCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 230, 235)
                        ),
                        new EmptyBorder(35, 45, 35, 45)
                )
        );

        mainCard.setPreferredSize(new Dimension(750, 550));

        // ===== TITLE =====
        JLabel title = new JLabel("About Car Rental System");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(NAVY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Your Journey, Our Priority");
        subtitle.setFont(new Font("Arial", Font.BOLD, 18));
        subtitle.setForeground(ACCENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ===== INTRODUCTION =====
        JTextArea description = new JTextArea(
                "Car Rental System is a vehicle rental management " +
                        "application designed to make renting cars simple " +
                        "and convenient.\n\n" +

                        "Customers can explore available vehicles, book cars " +
                        "according to their requirements, view their rental " +
                        "history and return rented vehicles.\n\n" +

                        "The system also provides administrative facilities " +
                        "for managing vehicles, customers, rental records " +
                        "and business reports."
        );

        description.setEditable(false);
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setFont(new Font("Arial", Font.PLAIN, 15));
        description.setForeground(TEXT);
        description.setBackground(Color.WHITE);
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ===== FEATURES =====
        JPanel featureCard = createInfoCard(
                "Our Services",
                "• Browse available company vehicles\n" +
                        "• Book vehicles for your journey\n" +
                        "• Return rented vehicles\n" +
                        "• Track rental history\n" +
                        "• Manage your customer profile"
        );

        // ===== TECHNOLOGY =====
        JPanel technologyCard = createInfoCard(
                "Technology Used",
                "Java • Java Swing • JDBC • PostgreSQL"
        );

        // ===== DEVELOPER =====
        JPanel developerCard = createInfoCard(
                "Project Information",
                "Developer: Salem Saudagar\n" +
                        "Project: Car Rental System\n" +
                        "Application Type: Desktop Application"
        );

        // ===== FOOTER =====
        JLabel footer = new JLabel(
                "Thank you for choosing Car Rental System!"
        );

        footer.setFont(new Font("Arial", Font.BOLD, 14));
        footer.setForeground(ACCENT);
        footer.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ===== ADD COMPONENTS =====
        mainCard.add(title);
        mainCard.add(Box.createRigidArea(new Dimension(0, 10)));

        mainCard.add(subtitle);
        mainCard.add(Box.createRigidArea(new Dimension(0, 25)));

        mainCard.add(description);
        mainCard.add(Box.createRigidArea(new Dimension(0, 20)));

        mainCard.add(featureCard);
        mainCard.add(Box.createRigidArea(new Dimension(0, 15)));

        mainCard.add(technologyCard);
        mainCard.add(Box.createRigidArea(new Dimension(0, 15)));

        mainCard.add(developerCard);
        mainCard.add(Box.createRigidArea(new Dimension(0, 20)));

        mainCard.add(footer);

        add(mainCard);
    }

    // ===== REUSABLE INFORMATION CARD =====
    private JPanel createInfoCard(String heading, String content) {

        JPanel card = new JPanel(new BorderLayout(10, 8));
        card.setBackground(new Color(248, 250, 253));

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 230, 235)
                        ),
                        new EmptyBorder(12, 18, 12, 18)
                )
        );

        JLabel title = new JLabel(heading);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setForeground(NAVY);

        JTextArea details = new JTextArea(content);
        details.setEditable(false);
        details.setOpaque(false);
        details.setLineWrap(true);
        details.setWrapStyleWord(true);
        details.setFont(new Font("Arial", Font.PLAIN, 14));
        details.setForeground(TEXT);

        card.add(title, BorderLayout.NORTH);
        card.add(details, BorderLayout.CENTER);

        card.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.setMaximumSize(new Dimension(660, 150));

        return card;
    }
}
