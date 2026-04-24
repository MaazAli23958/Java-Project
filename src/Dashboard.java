import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Dashboard extends JFrame {

    public Dashboard() {

        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {}

        setTitle("Gym Management Dashboard");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== SIDEBAR =====
        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(30, 30, 45));
        sidebar.setPreferredSize(new Dimension(200, getHeight()));
        sidebar.setLayout(new GridLayout(10, 1, 10, 10));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        sidebar.add(createMenuButton("Members"));
        sidebar.add(createMenuButton("Fees"));

        add(sidebar, BorderLayout.WEST);

        // ===== MAIN PANEL =====
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(245, 246, 250));
        add(main, BorderLayout.CENTER);

        // ===== HEADER =====
        JLabel header = new JLabel("Dashboard");
        header.setFont(new Font("Segoe UI", Font.BOLD, 28));
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 10));
        main.add(header, BorderLayout.NORTH);

        // ===== CONTENT WRAPPER =====
        JPanel content = new JPanel();
        content.setLayout(new BorderLayout(20, 20));
        content.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        content.setBackground(new Color(245, 246, 250));
        main.add(content, BorderLayout.CENTER);

        // ===== CARDS PANEL =====
        JPanel cards = new JPanel(new GridLayout(1, 3, 20, 20));
        cards.setOpaque(false);

        cards.add(createCard("Total Members", "120"));
        cards.add(createCard("Monthly Revenue", "₹75,500"));
        cards.add(createCard("New Joinings", "10"));

        content.add(cards, BorderLayout.NORTH);

        // ===== TABLE PANEL =====
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel tableTitle = new JLabel("Recent Members");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        tableTitle.setBorder(BorderFactory.createEmptyBorder(5, 5, 10, 5));

        tablePanel.add(tableTitle, BorderLayout.NORTH);

        String[] cols = {"ID", "Name", "Age", "Phone", "Type", "Date"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(50, 50, 70));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(table);
        tablePanel.add(scroll, BorderLayout.CENTER);

        content.add(tablePanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // ===== CARD =====
    JPanel createCard(String title, String value) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220,220,220)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JLabel v = new JLabel(value);
        v.setFont(new Font("Segoe UI", Font.BOLD, 26));

        card.add(t);
        card.add(Box.createVerticalStrut(10));
        card.add(v);

        return card;
    }

    // ===== BUTTON =====
    JButton createMenuButton(String text) {
    JButton btn = new JButton(text);
    btn.setFocusPainted(false);
    btn.setForeground(Color.WHITE);
    btn.setBackground(new Color(45, 50, 70));
    btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
    btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
    btn.setOpaque(true);
    btn.setContentAreaFilled(true);

    // HOVER EFFECT
    btn.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            btn.setBackground(new Color(70, 130, 180));
        }
        public void mouseExited(java.awt.event.MouseEvent evt) {
            btn.setBackground(new Color(45, 50, 70));
        }
    });

    // 🔥 CLICK ACTION
    btn.addActionListener(e -> {
        if (text.equals("Members")) {
            new MemberPage().setVisible(true);
        }
        else if (text.equals("Fees")) {
            new FeePage().setVisible(true);
        }
        else if (text.equals("Dashboard")) {
            JOptionPane.showMessageDialog(this, "Already on Dashboard");
        }
        else if (text.equals("Reports")) {
            JOptionPane.showMessageDialog(this, "Reports coming soon");
        }
    });

    return btn;
}
}