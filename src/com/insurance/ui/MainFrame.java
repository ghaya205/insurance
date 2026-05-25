package com.insurance.ui;

import com.insurance.entity.Role;
import com.insurance.entity.User;
import com.insurance.service.*;
import com.insurance.util.AppColors;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainFrame extends JFrame {

    private final User currentUser;

    // Services (shared instances)
    final UserService            userService            = new UserService();
    final FormuleService         formuleService         = new FormuleService();
    final CarSubscriptionService carService             = new CarSubscriptionService();
    final HouseSubscriptionService houseService         = new HouseSubscriptionService();
    final NotificationService    notificationService    = new NotificationService();

    public MainFrame(User currentUser) {
        this.currentUser = currentUser;

        setTitle("Insurance Manager - " + currentUser.getUsername() + " [" + currentUser.getRole() + "]");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 680);
        setLocationRelativeTo(null);
        buildUI();
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(AppColors.BG);

        // Top bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(AppColors.PRIMARY);
        topBar.setBorder(new EmptyBorder(10, 16, 10, 16));

        JLabel appTitle = new JLabel("🛡 Insurance Manager");
        appTitle.setFont(AppColors.titleFont());
        appTitle.setForeground(Color.WHITE);

        JLabel userInfo = new JLabel("Logged in as: " + currentUser.getUsername() + " | Role: " + currentUser.getRole());
        userInfo.setFont(AppColors.labelFont());
        userInfo.setForeground(new Color(200, 220, 255));

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBackground(AppColors.DANGER);
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFont(AppColors.boldFont());
        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame(userService).setVisible(true);
        });

        JPanel topRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        topRight.setOpaque(false);
        topRight.add(userInfo);
        topRight.add(logoutBtn);

        topBar.add(appTitle, BorderLayout.WEST);
        topBar.add(topRight, BorderLayout.EAST);

        // Tabs
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(AppColors.boldFont());
        tabs.setBackground(AppColors.PANEL_BG);

        // Car subscriptions tab (all roles)
        tabs.addTab("🚗 Car Subscriptions", new CarSubscriptionPanel(this, currentUser));

        // House subscriptions tab (all roles)
        tabs.addTab("🏠 House Subscriptions", new HouseSubscriptionPanel(this, currentUser));

        // Formulas tab (admin/agent)
        if (currentUser.getRole() == Role.ADMIN || currentUser.getRole() == Role.AGENT) {
            tabs.addTab("📋 Formulas", new FormulePanel(this));
        }

        // User management (admin only)
        if (currentUser.getRole() == Role.ADMIN) {
            tabs.addTab("👥 Users", new UserManagementPanel(this));
        }

        // Notifications
        tabs.addTab("🔔 Notifications", new NotificationPanel(this, currentUser));

        root.add(topBar, BorderLayout.NORTH);
        root.add(tabs, BorderLayout.CENTER);

        setContentPane(root);
    }
}
