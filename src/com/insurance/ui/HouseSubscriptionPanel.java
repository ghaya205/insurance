package com.insurance.ui;

import com.insurance.entity.HouseSubscription;
import com.insurance.entity.Role;
import com.insurance.entity.Status;
import com.insurance.entity.User;
import com.insurance.util.AppColors;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HouseSubscriptionPanel extends JPanel {

    private final MainFrame main;
    private final User currentUser;
    private JTable table;
    private DefaultTableModel tableModel;

    private static final String[] COLUMNS = {
        "ID", "Client Name", "Email", "Surface (m²)", "Rooms", "Status", "Total TTC", "Monthly"
    };

    public HouseSubscriptionPanel(MainFrame main, User currentUser) {
        this.main = main;
        this.currentUser = currentUser;
        setLayout(new BorderLayout());
        setBackground(AppColors.BG);
        buildUI();
    }

    private void buildUI() {
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        toolbar.setBackground(AppColors.BG);

        JButton addBtn = new JButton("➕ New Subscription");
        styleBtn(addBtn, AppColors.SECONDARY);
        addBtn.addActionListener(e -> openForm(null));

        JButton editBtn = new JButton("✏ Edit");
        styleBtn(editBtn, AppColors.PRIMARY);
        editBtn.addActionListener(e -> editSelected());

        JButton refreshBtn = new JButton("🔄 Refresh");
        styleBtn(refreshBtn, AppColors.WARNING);
        refreshBtn.addActionListener(e -> loadData());

        toolbar.add(addBtn);
        toolbar.add(editBtn);

        if (currentUser.getRole() == Role.ADMIN || currentUser.getRole() == Role.AGENT) {
            JButton statusBtn = new JButton("⚙ Change Status");
            styleBtn(statusBtn, new Color(100, 60, 180));
            statusBtn.addActionListener(e -> changeStatus());

            JButton deleteBtn = new JButton("🗑 Delete");
            styleBtn(deleteBtn, AppColors.DANGER);
            deleteBtn.addActionListener(e -> deleteSelected());

            toolbar.add(statusBtn);
            toolbar.add(deleteBtn);
        }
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
        List<HouseSubscription> list;
        if (currentUser.getRole() == Role.CLIENT) {
            list = main.houseService.getByUserId(currentUser.getId());
        } else {
            list = main.houseService.getAll();
        }
        for (HouseSubscription s : list) {
            tableModel.addRow(new Object[]{
                s.getId(), s.getName(), s.getEmail(),
                s.getSurfaceArea(), s.getRoomCount(),
                s.getStatusLabel(),
                String.format("%.2f", s.getTotalTTC()),
                String.format("%.2f", s.getMonthlyPayment())
            });
        }
    }

    private HouseSubscription getSelected() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Please select a row first."); return null; }
        long id = (long) tableModel.getValueAt(row, 0);
        return main.houseService.findById(id).orElse(null);
    }

    private void openForm(HouseSubscription existing) {
        HouseSubscriptionForm form = new HouseSubscriptionForm(
            (JFrame) SwingUtilities.getWindowAncestor(this), main, currentUser, existing
        );
        form.setVisible(true);
        loadData();
    }

    private void editSelected() {
        HouseSubscription s = getSelected();
        if (s != null) openForm(s);
    }

    private void deleteSelected() {
        HouseSubscription s = getSelected();
        if (s == null) return;
        int c = JOptionPane.showConfirmDialog(this,
            "Delete subscription for " + s.getName() + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (c == JOptionPane.YES_OPTION) {
            main.houseService.delete(s.getId());
            loadData();
        }
    }

    private void changeStatus() {
        HouseSubscription s = getSelected();
        if (s == null) return;
        String[] options = {Status.PENDING, Status.IN_REVIEW, Status.APPROVED, Status.REJECTED};
        String chosen = (String) JOptionPane.showInputDialog(
            this, "Choose new status:", "Change Status",
            JOptionPane.PLAIN_MESSAGE, null, options, s.getStatusLabel()
        );
        if (chosen != null) {
            main.houseService.updateStatus(s.getId(), chosen);
            main.notificationService.send(s.getUserId(),
                "Your house subscription #" + s.getId() + " status changed to: " + chosen);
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
