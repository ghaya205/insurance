package com.insurance.ui;

import com.insurance.entity.HouseSubscription;
import com.insurance.entity.User;
import com.insurance.util.AppColors;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class HouseSubscriptionForm extends JDialog {

    private final MainFrame main;
    private final User currentUser;
    private final HouseSubscription existing;

    private JTextField nameField, emailField, phoneField;
    private JSpinner ageSpinner, roomCountSpinner;
    private JSpinner surfaceSpinner;
    private JCheckBox fireCb, theftCb, waterCb;
    private JSpinner fireAmt, theftAmt, waterAmt;

    public HouseSubscriptionForm(JFrame parent, MainFrame main, User currentUser, HouseSubscription existing) {
        super(parent, existing == null ? "New House Subscription" : "Edit House Subscription", true);
        this.main = main;
        this.currentUser = currentUser;
        this.existing = existing;
        setSize(540, 580);
        setLocationRelativeTo(parent);
        buildUI();
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(AppColors.PANEL_BG);

        JLabel title = new JLabel(existing == null ? "New House Insurance Subscription" : "Edit House Subscription",
                SwingConstants.CENTER);
        title.setFont(AppColors.titleFont());
        title.setForeground(AppColors.PRIMARY);
        title.setBorder(new EmptyBorder(16, 0, 8, 0));

        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
        form.setBorder(new EmptyBorder(10, 30, 10, 30));
        form.setBackground(AppColors.PANEL_BG);

        nameField     = new JTextField();
        emailField    = new JTextField();
        phoneField    = new JTextField();
        ageSpinner    = new JSpinner(new SpinnerNumberModel(30, 18, 99, 1));
        roomCountSpinner = new JSpinner(new SpinnerNumberModel(3, 1, 20, 1));
        surfaceSpinner = new JSpinner(new SpinnerNumberModel(80.0, 10.0, 5000.0, 10.0));

        fireCb  = new JCheckBox("Fire Coverage");
        theftCb = new JCheckBox("Theft Coverage");
        waterCb = new JCheckBox("Water Damage Coverage");

        fireAmt  = new JSpinner(new SpinnerNumberModel(5000.0, 0.0, 500000.0, 1000.0));
        theftAmt = new JSpinner(new SpinnerNumberModel(3000.0, 0.0, 500000.0, 1000.0));
        waterAmt = new JSpinner(new SpinnerNumberModel(2000.0, 0.0, 500000.0, 1000.0));

        addRow(form, "Client Name:", nameField);
        addRow(form, "Email:", emailField);
        addRow(form, "Phone:", phoneField);
        addRow(form, "Age:", ageSpinner);
        addRow(form, "Surface Area (m²):", surfaceSpinner);
        addRow(form, "Room Count:", roomCountSpinner);
        addRow(form, "", new JLabel("--- Coverages ---"));
        addRow(form, fireCb,  "Fire Coverage Amount:", fireAmt);
        addRow(form, theftCb, "Theft Coverage Amount:", theftAmt);
        addRow(form, waterCb, "Water Damage Amount:", waterAmt);

        if (existing != null) {
            nameField.setText(existing.getName());
            emailField.setText(existing.getEmail());
            phoneField.setText(existing.getPhone());
            ageSpinner.setValue(existing.getAge());
            surfaceSpinner.setValue(existing.getSurfaceArea());
            roomCountSpinner.setValue(existing.getRoomCount());
            fireCb.setSelected(existing.isCoverageFire());
            theftCb.setSelected(existing.isCoverageTheft());
            waterCb.setSelected(existing.isCoverageWaterDamage());
            fireAmt.setValue(existing.getCoverageFireAmount());
            theftAmt.setValue(existing.getCoverageTheftAmount());
            waterAmt.setValue(existing.getCoverageWaterDamageAmount());
        } else if (currentUser.getRole().name().equals("CLIENT")) {
            emailField.setText(currentUser.getEmail());
            nameField.setText(currentUser.getUsername());
        }

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 12));
        btnPanel.setBackground(AppColors.PANEL_BG);

        JButton saveBtn = new JButton("💾 Save");
        saveBtn.setBackground(AppColors.SECONDARY);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(AppColors.boldFont());
        saveBtn.setFocusPainted(false);
        saveBtn.addActionListener(e -> save());

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setFont(AppColors.boldFont());
        cancelBtn.setFocusPainted(false);
        cancelBtn.addActionListener(e -> dispose());

        btnPanel.add(saveBtn);
        btnPanel.add(cancelBtn);

        root.add(title, BorderLayout.NORTH);
        root.add(new JScrollPane(form), BorderLayout.CENTER);
        root.add(btnPanel, BorderLayout.SOUTH);
        setContentPane(root);
    }

    private void addRow(JPanel panel, String label, JComponent field) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(AppColors.boldFont());
        panel.add(lbl);
        panel.add(field);
    }

    private void addRow(JPanel panel, JCheckBox cb, String amtLabel, JSpinner amt) {
        cb.setFont(AppColors.boldFont());
        cb.setBackground(AppColors.PANEL_BG);
        panel.add(cb);
        JPanel sub = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        sub.setBackground(AppColors.PANEL_BG);
        sub.add(new JLabel(amtLabel));
        sub.add(amt);
        panel.add(sub);
    }

    private void save() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        if (name.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Email are required.");
            return;
        }

        HouseSubscription sub = existing != null ? existing : new HouseSubscription();
        sub.setName(name);
        sub.setEmail(email);
        sub.setPhone(phoneField.getText().trim());
        sub.setAge((int) ageSpinner.getValue());
        sub.setSurfaceArea(((Number) surfaceSpinner.getValue()).doubleValue());
        sub.setRoomCount((int) roomCountSpinner.getValue());
        sub.setUserId(currentUser.getId());

        sub.setCoverageFire(fireCb.isSelected());
        sub.setCoverageTheft(theftCb.isSelected());
        sub.setCoverageWaterDamage(waterCb.isSelected());
        sub.setCoverageFireAmount(((Number) fireAmt.getValue()).doubleValue());
        sub.setCoverageTheftAmount(((Number) theftAmt.getValue()).doubleValue());
        sub.setCoverageWaterDamageAmount(((Number) waterAmt.getValue()).doubleValue());

        main.houseService.save(sub);
        JOptionPane.showMessageDialog(this, "House subscription saved!");
        dispose();
    }
}
