package com.insurance.ui;

import com.insurance.entity.Role;
import com.insurance.entity.User;
import com.insurance.util.AppColors;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UserManagementPanel extends JPanel {

    private final MainFrame main;
    private JTable table;
    private DefaultTableModel tableModel;

    private static final String[] COLUMNS = {"ID", "Username", "Email", "Role"};

    public UserManagementPanel(MainFrame main) {
        this.main = main;
        setLayout(new BorderLayout());
        setBackground(AppColors.BG);
        buildUI();
    }

    private void buildUI() {
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        toolbar.setBackground(AppColors.BG);

        JButton addBtn = new JButton("➕ Add User");
        styleBtn(addBtn, AppColors.SECONDARY);
        addBtn.addActionListener(e -> openAddDialog());

        JButton deleteBtn = new JButton("🗑 Delete");
        styleBtn(deleteBtn, AppColors.DANGER);
        deleteBtn.addActionListener(e -> deleteSelected());

        JButton refreshBtn = new JButton("🔄 Refresh");
        styleBtn(refreshBtn, AppColors.WARNING);
        refreshBtn.addActionListener(e -> loadData());

        toolbar.add(addBtn);
        toolbar.add(deleteBtn);
        toolbar.add(refreshBtn);

        tableModel = new DefaultTableModel(COLUMNS, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setFont(AppColors.labelFont());
        table.setRowHeight(26);
        table.getTableHeader().setFont(AppColors.boldFont());
        table.setSelectionBackground(new Color(220, 235, 255));
        table.setGridColor(AppColors.BORDER);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(AppColors.BORDER));

        add(toolbar, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        loadData();
    }

    void loadData() {
        tableModel.setRowCount(0);
        List<User> users = main.userService.getAllUsers();
        for (User u : users) {
            tableModel.addRow(new Object[]{u.getId(), u.getUsername(), u.getEmail(), u.getRole()});
        }
    }

    private void openAddDialog() {
        JTextField usernameF = new JTextField();
        JTextField emailF    = new JTextField();
        JPasswordField pwdF  = new JPasswordField();
        JComboBox<Role> roleBox = new JComboBox<>(Role.values());

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("Username:")); form.add(usernameF);
        form.add(new JLabel("Email:"));    form.add(emailF);
        form.add(new JLabel("Password:")); form.add(pwdF);
        form.add(new JLabel("Role:"));     form.add(roleBox);

        int result = JOptionPane.showConfirmDialog(this, form, "Add New User",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String username = usernameF.getText().trim();
            String email    = emailF.getText().trim();
            String password = new String(pwdF.getPassword());
            Role role       = (Role) roleBox.getSelectedItem();

            if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required.");
                return;
            }

            String error = main.userService.register(username, email, password, role);
            if (error != null) {
                JOptionPane.showMessageDialog(this, error);
            } else {
                JOptionPane.showMessageDialog(this, "User created successfully!");
                loadData();
            }
        }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a user first."); return; }
        long id       = (long) tableModel.getValueAt(row, 0);
        String uname  = (String) tableModel.getValueAt(row, 1);
        int confirm = JOptionPane.showConfirmDialog(this,
            "Delete user: " + uname + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            main.userService.deleteUser(id);
            loadData();
        }
    }

    private void styleBtn(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(AppColors.boldFont());
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(6, 14, 6, 14));
    }
}
