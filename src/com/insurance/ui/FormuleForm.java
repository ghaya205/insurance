package com.insurance.ui;

import com.insurance.entity.Formule;
import com.insurance.util.AppColors;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FormuleForm extends JDialog {

    private final MainFrame main;
    private final Formule existing;

    private JTextField nameField, descField, startDateField, endDateField;
    private JSpinner priceSpinner;
    private JCheckBox volCb, incendieCb, decesCb, brisCb;
    private JSpinner volAmt, incendieAmt, decesAmt, brisAmt;

    public FormuleForm(JFrame parent, MainFrame main, Formule existing) {
        super(parent, existing == null ? "New Formula" : "Edit Formula", true);
        this.main = main;
        this.existing = existing;
        setSize(500, 560);
        setLocationRelativeTo(parent);
        buildUI();
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(AppColors.PANEL_BG);

        JLabel title = new JLabel(existing == null ? "New Insurance Formula" : "Edit Formula",
                SwingConstants.CENTER);
        title.setFont(AppColors.titleFont());
        title.setForeground(AppColors.PRIMARY);
        title.setBorder(new EmptyBorder(16, 0, 8, 0));

        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));
        form.setBorder(new EmptyBorder(10, 30, 10, 30));
        form.setBackground(AppColors.PANEL_BG);

        nameField      = new JTextField();
        descField      = new JTextField();
        startDateField = new JTextField("2025-01-01");
        endDateField   = new JTextField("2026-01-01");
        priceSpinner   = new JSpinner(new SpinnerNumberModel(500.0, 0.0, 100000.0, 50.0));

        volCb      = new JCheckBox("Theft (Vol)");
        incendieCb = new JCheckBox("Fire (Incendie)");
        decesCb    = new JCheckBox("Death (Décès)");
        brisCb     = new JCheckBox("Glass Break (Bris de Glace)");

        volAmt      = new JSpinner(new SpinnerNumberModel(5000.0, 0.0, 999999.0, 500.0));
        incendieAmt = new JSpinner(new SpinnerNumberModel(5000.0, 0.0, 999999.0, 500.0));
        decesAmt    = new JSpinner(new SpinnerNumberModel(10000.0, 0.0, 999999.0, 1000.0));
        brisAmt     = new JSpinner(new SpinnerNumberModel(1000.0, 0.0, 999999.0, 200.0));

        addRow(form, "Formula Name:", nameField);
        addRow(form, "Description:", descField);
        addRow(form, "Price (TND):", priceSpinner);
        addRow(form, "Start Date:", startDateField);
        addRow(form, "End Date:", endDateField);
        addCovRow(form, volCb, volAmt);
        addCovRow(form, incendieCb, incendieAmt);
        addCovRow(form, decesCb, decesAmt);
        addCovRow(form, brisCb, brisAmt);

        if (existing != null) {
            nameField.setText(existing.getName());
            descField.setText(existing.getDescription());
            priceSpinner.setValue(existing.getPrice());
            if (existing.getStartDate() != null) startDateField.setText(existing.getStartDate());
            if (existing.getEndDate() != null) endDateField.setText(existing.getEndDate());
            volCb.setSelected(existing.isCoverageVol());
            incendieCb.setSelected(existing.isCoverageIncendie());
            decesCb.setSelected(existing.isCoverageDeces());
            brisCb.setSelected(existing.isCoverageBrisGlace());
            volAmt.setValue(existing.getCoverageVolAmount());
            incendieAmt.setValue(existing.getCoverageIncendieAmount());
            decesAmt.setValue(existing.getCoverageDecesAmount());
            brisAmt.setValue(existing.getCoverageBrisGlaceAmount());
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

    private void addRow(JPanel p, String label, JComponent c) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(AppColors.boldFont());
        p.add(lbl);
        p.add(c);
    }

    private void addCovRow(JPanel p, JCheckBox cb, JSpinner amt) {
        cb.setFont(AppColors.boldFont());
        cb.setBackground(AppColors.PANEL_BG);
        p.add(cb);
        p.add(amt);
    }

    private void save() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Formula name is required.");
            return;
        }
        Formule f = existing != null ? existing : new Formule();
        f.setName(name);
        f.setDescription(descField.getText().trim());
        f.setPrice(((Number) priceSpinner.getValue()).doubleValue());
        f.setStartDate(startDateField.getText().trim());
        f.setEndDate(endDateField.getText().trim());

        f.setCoverageVol(volCb.isSelected());
        f.setCoverageIncendie(incendieCb.isSelected());
        f.setCoverageDeces(decesCb.isSelected());
        f.setCoverageBrisGlace(brisCb.isSelected());
        f.setCoverageVolAmount(((Number) volAmt.getValue()).doubleValue());
        f.setCoverageIncendieAmount(((Number) incendieAmt.getValue()).doubleValue());
        f.setCoverageDecesAmount(((Number) decesAmt.getValue()).doubleValue());
        f.setCoverageBrisGlaceAmount(((Number) brisAmt.getValue()).doubleValue());

        main.formuleService.save(f);
        JOptionPane.showMessageDialog(this, "Formula saved!");
        dispose();
    }
}
