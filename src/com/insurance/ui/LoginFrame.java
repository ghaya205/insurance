package com.insurance.ui;

import com.insurance.entity.User;
import com.insurance.service.UserService;
import com.insurance.util.AppColors;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final UserService userService;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JLabel messageLabel;

    public LoginFrame(UserService userService) {
        this.userService = userService;
        setTitle("Insurance Manager - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 380);
        setLocationRelativeTo(null);
        setResizable(false);
        buildUI();
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(AppColors.BG);

        // Header
        JPanel header = new JPanel();
        header.setBackground(AppColors.PRIMARY);
        header.setBorder(new EmptyBorder(24, 20, 24, 20));
        JLabel title = new JLabel("🛡 Insurance Manager");
        title.setFont(AppColors.titleFont());
        title.setForeground(Color.WHITE);
        header.add(title);

        // Form
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(AppColors.PANEL_BG);
        form.setBorder(new EmptyBorder(30, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = 2;

        JLabel emailLbl = new JLabel("Email:");
        emailLbl.setFont(AppColors.boldFont());
        gbc.gridy = 0; gbc.gridx = 0;
        form.add(emailLbl, gbc);

        emailField = new JTextField();
        emailField.setFont(AppColors.labelFont());
        emailField.setPreferredSize(new Dimension(280, 32));
        gbc.gridy = 1;
        form.add(emailField, gbc);

        JLabel pwdLbl = new JLabel("Password:");
        pwdLbl.setFont(AppColors.boldFont());
        gbc.gridy = 2;
        form.add(pwdLbl, gbc);

        passwordField = new JPasswordField();
        passwordField.setFont(AppColors.labelFont());
        passwordField.setPreferredSize(new Dimension(280, 32));
        gbc.gridy = 3;
        form.add(passwordField, gbc);

        messageLabel = new JLabel(" ");
        messageLabel.setForeground(AppColors.DANGER);
        messageLabel.setFont(AppColors.labelFont());
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 4;
        form.add(messageLabel, gbc);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBackground(AppColors.PRIMARY);
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(AppColors.boldFont());
        loginBtn.setFocusPainted(false);
        loginBtn.setPreferredSize(new Dimension(280, 36));
        gbc.gridy = 5;
        form.add(loginBtn, gbc);

        loginBtn.addActionListener(e -> doLogin());
        passwordField.addActionListener(e -> doLogin());

        root.add(header, BorderLayout.NORTH);
        root.add(form, BorderLayout.CENTER);

        JLabel hint = new JLabel("Default admin: admin@insurance.com / 0000", SwingConstants.CENTER);
        hint.setFont(new Font("SansSerif", Font.ITALIC, 11));
        hint.setForeground(AppColors.MUTED);
        hint.setBorder(new EmptyBorder(0, 0, 10, 0));
        root.add(hint, BorderLayout.SOUTH);

        setContentPane(root);
    }

    private void doLogin() {
        String email    = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Please fill in all fields.");
            return;
        }

        User user = userService.login(email, password);
        if (user == null) {
            messageLabel.setText("Invalid email or password.");
            passwordField.setText("");
        } else {
            dispose();
            new MainFrame(user).setVisible(true);
        }
    }
}
