import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FeePage extends JFrame {

    JTextField memberIdField, amountField, dateField;
    JTable table;
    DefaultTableModel model;

    FeePage() {
        setTitle("Fees");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 🔹 Top panel (form)
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        memberIdField = new JTextField(10);
        amountField = new JTextField(10);
        dateField = new JTextField(10);

        JButton addBtn = new JButton("Add Payment");

        top.add(new JLabel("Member ID"));
        top.add(memberIdField);
        top.add(new JLabel("Amount"));
        top.add(amountField);
        top.add(new JLabel("Date"));
        top.add(dateField);
        top.add(addBtn);

        // 🔹 Table
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"ID", "Member ID", "Amount", "Date"});

        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        // 🔹 Add to frame
        add(top, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // 🔹 Button action
        addBtn.addActionListener(e -> addPayment());

        setVisible(true);

        loadData(); // VERY IMPORTANT
    }

    // 🔹 Insert into table (temporary)
    void addPayment() {
        String memberId = memberIdField.getText();
        String amount = amountField.getText();
        String date = dateField.getText();

        model.addRow(new Object[]{model.getRowCount()+1, memberId, amount, date});
    }

    // 🔹 Load data from DB
    void loadData() {
        try {
            java.sql.Connection con = DBConnection.getConnection();
            java.sql.Statement st = con.createStatement();
            java.sql.ResultSet rs = st.executeQuery("SELECT * FROM fees");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getInt("member_id"),
                        rs.getDouble("amount"),
                        rs.getString("date")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}