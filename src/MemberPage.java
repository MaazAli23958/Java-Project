import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MemberPage extends JFrame {

    JTextField nameField, ageField, phoneField, typeField, dateField;
    JTable table;
    DefaultTableModel model;

    MemberPage() {
        setTitle("Members");
        setSize(800, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // 🔹 TOP FORM
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        nameField = new JTextField(10);
        ageField = new JTextField(5);
        phoneField = new JTextField(10);
        typeField = new JTextField(8);
        dateField = new JTextField(8);

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");

        top.add(new JLabel("Name"));
        top.add(nameField);

        top.add(new JLabel("Age"));
        top.add(ageField);

        top.add(new JLabel("Phone"));
        top.add(phoneField);

        top.add(new JLabel("Type"));
        top.add(typeField);

        top.add(new JLabel("Date"));
        top.add(dateField);

        top.add(addBtn);
        top.add(updateBtn);
        top.add(deleteBtn);

        // 🔹 TABLE
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"ID", "Name", "Age", "Phone", "Type", "Date"});

        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        // 🔹 ADD TO FRAME
        add(top, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // 🔹 BUTTON ACTIONS
        addBtn.addActionListener(e -> addMember());
        updateBtn.addActionListener(e -> updateMember());
        deleteBtn.addActionListener(e -> deleteMember());

        // 🔹 Load DB Data
        loadData();

        setVisible(true);
    }

    void addMember() {
    try {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO members(name, age, phone, type, date) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, nameField.getText());
        ps.setInt(2, Integer.parseInt(ageField.getText()));
        ps.setString(3, phoneField.getText());
        ps.setString(4, typeField.getText());
        ps.setString(5, dateField.getText());

        int rows = ps.executeUpdate();

        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "Member Added Successfully");
        }

        loadData();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    void updateMember() {
    int row = table.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Select a row first!");
        return;
    }

    String name = nameField.getText();
    String ageText = ageField.getText();
    String phone = phoneField.getText();

    if (name.isEmpty() || ageText.isEmpty() || phone.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Fill all fields!");
        return;
    }

    try {
        int id = (int) model.getValueAt(row, 0);

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "UPDATE members SET name=?, age=?, phone=?, type=?, date=? WHERE id=?"
        );

        ps.setString(1, name);
        ps.setInt(2, Integer.parseInt(ageText));
        ps.setString(3, phone);
        ps.setString(4, typeField.getText());
        ps.setString(5, dateField.getText());
        ps.setInt(6, id);

        ps.executeUpdate();
        loadData();

        JOptionPane.showMessageDialog(this, "Updated successfully!");

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    void deleteMember() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        try {
            int id = (int) model.getValueAt(row, 0);

            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM members WHERE id=?"
            );

            ps.setInt(1, id);
            ps.executeUpdate();

            loadData();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void loadData() {
        try {
            model.setRowCount(0);

            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM members");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("phone"),
                        rs.getString("type"),
                        rs.getString("date")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}