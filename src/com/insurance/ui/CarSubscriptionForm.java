package com.insurance.ui;

import com.insurance.entity.CarSubscription;
import com.insurance.entity.Formule;
import com.insurance.entity.User;
import com.insurance.util.AppColors;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class CarSubscriptionForm extends JDialog {

    private final MainFrame main;
    private final User currentUser;
    private final CarSubscription existing;

    private JTextField nameField, emailField, phoneField, cinField, carTypeField;
    private JSpinner ageSpinner, carAgeSpinner;
    private JSpinner carCostSpinner;
    private JComboBox<Formule> formuleCombo;

    public CarSubscriptionForm(JFrame parent, MainFrame main, User currentUser, CarSubscription existing) {
        super(parent, existing == null ? "New Car Subscription" : "Edit Car Subscription", true);
        this.main = main;
        this.currentUser = currentUser;
        this.existing = existing;
        setSize(520, 560);
        setLocationRelativeTo(parent);
        buildUI();
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(AppColors.PANEL_BG);

        JLabel title = new JLabel(existing == null ? "New Car Insurance Subscription" : "Edit Car Subscription",
                SwingConstants.CENTER);
        title.setFont(AppColors.titleFont());
        title.setForeground(AppColors.PRIMARY);
        title.setBorder(new EmptyBorder(16, 0, 8, 0));

        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
        form.setBorder(new EmptyBorder(10, 30, 10, 30));
        form.setBackground(AppColors.PANEL_BG);

        // Fields
        nameField    = new JTextField();
        emailField   = new JTextField();
        phoneField   = new JTextField();
        cinField     = new JTextField();
        carTypeField = new JTextField();
        ageSpinner    = new JSpinner(new SpinnerNumberModel(25, 18, 99, 1));
        carAgeSpinner = new JSpinner(new SpinnerNumberModel(1, 0, 50, 1));
        carCostSpinner = new JSpinner(new SpinnerNumberModel(10000.0, 500.0, 500000.0, 500.0));
        ((JSpinner.NumberEditor) carCostSpinner.getEditor()).getFormat().setMaximumFractionDigits(2);

        // Formulas
        List<Formule> formules = main.formuleService.getAllFormules();
        formuleCombo = new JComboBox<>(formules.toArray(new Formule[0]));

        addRow(form, "Client Name:", nameField);
        addRow(form, "Email:", emailField);
        addRow(form, "Phone:", phoneField);
        addRow(form, "CIN:", cinField);
        addRow(form, "Age:", ageSpinner);
        addRow(form, "Car Type:", carTypeField);
        addRow(form, "Car Cost (TND):", carCostSpinner);
        addRow(form, "Car Age (years):", carAgeSpinner);
        addRow(form, "Formula:", formuleCombo);

        // Pre-fill if editing
        if (existing != null) {
            nameField.setText(existing.getName());
            emailField.setText(existing.getEmail());
            phoneField.setText(existing.getPhone());
            cinField.setText(existing.getCin());
            ageSpinner.setValue(existing.getAge());
            carTypeField.setText(existing.getCarType());
            carCostSpinner.setValue(existing.getCarCost());
            carAgeSpinner.setValue(existing.getCarAge());
            // Pre-select formula
            for (int i = 0; i < formuleCombo.getItemCount(); i++) {
                if (formuleCombo.getItemAt(i).getName().equals(existing.getFormulaName())) {
                    formuleCombo.setSelectedIndex(i);
                    break;
                }
            }
        } else {
            // Pre-fill email from logged-in client
            if (currentUser.getRole().name().equals("CLIENT")) {
                emailField.setText(currentUser.getEmail());
                nameField.setText(currentUser.getUsername());
            }
        }

        // Buttons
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

    private void save() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        if (name.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Email are required.");
            return;
        }

        CarSubscription sub = existing != null ? existing : new CarSubscription();
        sub.setName(name);
        sub.setEmail(email);
        sub.setPhone(phoneField.getText().trim());
        sub.setCin(cinField.getText().trim());
        sub.setAge((int) ageSpinner.getValue());
        sub.setCarType(carTypeField.getText().trim());
        sub.setCarCost(((Number) carCostSpinner.getValue()).doubleValue());
        sub.setCarAge((int) carAgeSpinner.getValue());
        sub.setUserId(currentUser.getId());

        Formule f = (Formule) formuleCombo.getSelectedItem();
        if (f != null) {
            sub.setFormulaName(f.getName());
            sub.setFormuleId(f.getId());
        }

        main.carService.save(sub);
        JOptionPane.showMessageDialog(this, "Subscription saved successfully!");
        dispose();
    }
}
