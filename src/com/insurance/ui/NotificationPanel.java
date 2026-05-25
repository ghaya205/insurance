package com.insurance.ui;

import com.insurance.entity.Notification;
import com.insurance.entity.Role;
import com.insurance.entity.User;
import com.insurance.util.AppColors;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class NotificationPanel extends JPanel {

    private final MainFrame main;
    private final User currentUser;
    private DefaultListModel<String> listModel;

    public NotificationPanel(MainFrame main, User currentUser) {
        this.main = main;
        this.currentUser = currentUser;
        setLayout(new BorderLayout());
        setBackground(AppColors.BG);
        buildUI();
    }

    private void buildUI() {
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        toolbar.setBackground(AppColors.BG);

        JButton refreshBtn = new JButton("🔄 Refresh");
        styleBtn(refreshBtn, AppColors.PRIMARY);
        refreshBtn.addActionListener(e -> loadData());

        JButton markBtn = new JButton("✔ Mark All Seen");
        styleBtn(markBtn, AppColors.SECONDARY);
        markBtn.addActionListener(e -> {
            main.notificationService.markAllSeen(currentUser.getId());
            loadData();
        });

        toolbar.add(refreshBtn);
        toolbar.add(markBtn);

        // Admin can send notifications
        if (currentUser.getRole() == Role.ADMIN || currentUser.getRole() == Role.AGENT) {
            JButton sendBtn = new JButton("📤 Send Notification");
            styleBtn(sendBtn, new Color(100, 60, 180));
            sendBtn.addActionListener(e -> sendNotification());
            toolbar.add(sendBtn);
        }

        listModel = new DefaultListModel<>();
        JList<String> notifList = new JList<>(listModel);
        notifList.setFont(AppColors.labelFont());
        notifList.setFixedCellHeight(40);
        notifList.setCellRenderer(new NotifRenderer());

        JScrollPane scroll = new JScrollPane(notifList);
        scroll.setBorder(BorderFactory.createLineBorder(AppColors.BORDER));

        add(toolbar, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        loadData();
    }

    private void loadData() {
        listModel.clear();
        List<Notification> notifs = main.notificationService.getForUser(currentUser.getId());
        if (notifs.isEmpty()) {
            listModel.addElement("  No notifications.");
        } else {
            for (Notification n : notifs) {
                String prefix = n.isSeen() ? "  ✓ " : "  🔔 ";
                listModel.addElement(prefix + n.getMessage() + "   [" + n.getCreatedAt().substring(0, 16) + "]");
            }
        }
    }

    private void sendNotification() {
        List<com.insurance.entity.User> users = main.userService.getAllUsers();
        com.insurance.entity.User[] userArr = users.toArray(new com.insurance.entity.User[0]);
        com.insurance.entity.User target = (com.insurance.entity.User) JOptionPane.showInputDialog(
            this, "Send to:", "Select User",
            JOptionPane.PLAIN_MESSAGE, null, userArr, userArr.length > 0 ? userArr[0] : null
        );
        if (target == null) return;

        String msg = JOptionPane.showInputDialog(this, "Message:");
        if (msg != null && !msg.trim().isEmpty()) {
            main.notificationService.send(target.getId(), msg.trim());
            JOptionPane.showMessageDialog(this, "Notification sent!");
        }
    }

    private void styleBtn(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(AppColors.boldFont());
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(6, 14, 6, 14));
    }

    // Custom cell renderer
    static class NotifRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value,
                int index, boolean isSelected, boolean cellHasFocus) {
            JLabel lbl = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            String text = value.toString();
            if (text.contains("🔔")) {
                lbl.setForeground(isSelected ? Color.WHITE : AppColors.PRIMARY);
                lbl.setFont(lbl.getFont().deriveFont(Font.BOLD));
            } else {
                lbl.setForeground(isSelected ? Color.WHITE : AppColors.MUTED);
            }
            lbl.setBorder(new EmptyBorder(8, 12, 8, 12));
            return lbl;
        }
    }
}
