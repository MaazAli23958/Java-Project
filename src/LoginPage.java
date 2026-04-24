import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class LoginPage extends JFrame {

    JTextField user;
    JPasswordField pass;

    LoginPage() {
        setTitle("Gym System");
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(Theme.light);
        panel.setLayout(new GridBagLayout());

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10,10,10,10);

        JLabel title = new JLabel("Gym Login");
        title.setFont(Theme.titleFont);

        JLabel userLabel = new JLabel("Username");
        user = new JTextField(15);
        JLabel passLabel = new JLabel("Password");
        pass = new JPasswordField(15);

        JButton btn = new JButton("Login");
        btn.setBackground(Theme.primary);
        btn.setForeground(Color.BLACK);

        g.gridx=0; g.gridy=0;
        panel.add(title,g);

        g.gridx=0; g.gridy=1;
        panel.add(userLabel, g);

        g.gridy=2;
        panel.add(user,g);

        g.gridy=3;
        panel.add(passLabel,g);

        g.gridy=4;
        panel.add(pass,g);

        g.gridy++;
        panel.add(btn,g);

        btn.addActionListener(e -> login());

        add(panel);
        setVisible(true);
    }

    void login() {
    try {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM users WHERE username=? AND password=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, user.getText());
        ps.setString(2, pass.getText());

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            new Dashboard();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Login");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
