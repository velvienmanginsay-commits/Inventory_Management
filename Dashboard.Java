import javax.swing.*;
import java.awt.*;

public class Dashboard {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Inventory System - Dashboard");
        frame.setSize(750, 480);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // SIDEBAR NAVIGATION
        JPanel navPanel = new JPanel(new GridLayout(6, 1, 8, 12));
        navPanel.setBackground(new Color(30, 41, 59));
        navPanel.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));
        navPanel.setPreferredSize(new Dimension(190, 0));

        JLabel brand = new JLabel("INVENTORY", SwingConstants.CENTER);
        brand.setForeground(Color.WHITE);
        brand.setFont(new Font("Arial", Font.BOLD, 18));

        JButton btnDashboard = new JButton("Dashboard");
        JButton btnManage = new JButton("Manage Items");
        JButton btnLogout = new JButton("Logout");

        btnDashboard.setBackground(new Color(37, 99, 235));
        btnDashboard.setForeground(Color.WHITE);

        navPanel.add(brand);
        navPanel.add(btnDashboard);
        navPanel.add(btnManage);
        navPanel.add(new JLabel()); // Spacer
        navPanel.add(new JLabel()); // Spacer
        navPanel.add(btnLogout);

        // MAIN DASHBOARD CONTENT
        JPanel contentPanel = new JPanel(new BorderLayout(15, 15));
        contentPanel.setBackground(new Color(248, 250, 252));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel welcomeLabel = new JLabel("Welcome to Inventory Management Dashboard");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        contentPanel.add(welcomeLabel, BorderLayout.NORTH);

        // SUMMARY CARDS GRID
        JPanel cardsPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        cardsPanel.setOpaque(false);

        cardsPanel.add(createStatCard("Total Products", "0", new Color(59, 130, 246)));
        cardsPanel.add(createStatCard("Total Stock Qty", "0", new Color(16, 185, 129)));
        cardsPanel.add(createStatCard("Low Stock Items", "0", new Color(245, 158, 11)));
        cardsPanel.add(createStatCard("Categories", "0", new Color(139, 92, 246)));

        contentPanel.add(cardsPanel, BorderLayout.CENTER);

        // BUTTON ACTIONS (NAVIGATION)
        btnManage.addActionListener(e -> {
            frame.dispose(); // I-close ang Dashboard
            Inventorymanagement.main(null); // Ablihan ang Manage Items / Table
        });

        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(frame, "Sigurado ka nga mo-logout?", "Confirm Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                frame.dispose();
                LoginForm.main(null); // Balik sa LoginForm
            }
        });

        frame.add(navPanel, BorderLayout.WEST);
        frame.add(contentPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    // Helper method para sa nindot nga Dashboard Cards
    private static JPanel createStatCard(String title, String value, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 5, 0, 0, accentColor),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Arial", Font.PLAIN, 14));
        lblTitle.setForeground(Color.GRAY);

        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Arial", Font.BOLD, 28));
        lblValue.setForeground(new Color(30, 41, 59));

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);
        return card;
    }
}