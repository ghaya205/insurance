package com.insurance.ui;

import com.insurance.entity.Formule;
import com.insurance.util.AppColors;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FormulePanel extends JPanel {

    private final MainFrame main;
    private JTable table;
    private DefaultTableModel tableModel;

    private static final String[] COLUMNS = {
        "ID", "Name", "Description", "Price (TND)", "Vol", "Incendie", "Décès", "Bris Glace"
    };

    public FormulePanel(MainFrame main) {
        this.main = main;
        setLayout(new BorderLayout());
        setBackground(AppColors.BG);
        buildUI();
    }

    private void buildUI() {
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        toolbar.setBackground(AppColors.BG);

        JButton addBtn = new JButton("➕ New Formula");
        styleBtn(addBtn, AppColors.SECONDARY);
        addBtn.addActionListener(e -> openForm(null));

        JButton editBtn = new JButton("✏ Edit");
        styleBtn(editBtn, AppColors.PRIMARY);
        editBtn.addActionListener(e -> editSelected());

        JButton deleteBtn = new JButton("🗑 Delete");
        styleBtn(deleteBtn, AppColors.DANGER);
        deleteBtn.addActionListener(e -> deleteSelected());

        JButton refreshBtn = new JButton("🔄 Refresh");
        styleBtn(refreshBtn, AppColors.WARNING);
        refreshBtn.addActionListener(e -> loadData());

        toolbar.add(addBtn);
        toolbar.add(editBtn);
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
        List<Formule> list = main.formuleService.getAllFormules();
        for (Formule f : list) {
            tableModel.addRow(new Object[]{
                f.getId(), f.getName(), f.getDescription(),
                String.format("%.2f", f.getPrice()),
                f.isCoverageVol() ? "✓ " + f.getCoverageVolAmount() : "—",
                f.isCoverageIncendie() ? "✓ " + f.getCoverageIncendieAmount() : "—",
                f.isCoverageDeces() ? "✓ " + f.getCoverageDecesAmount() : "—",
                f.isCoverageBrisGlace() ? "✓ " + f.getCoverageBrisGlaceAmount() : "—"
            });
        }
    }

    private Formule getSelected() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Please select a row first."); return null; }
        long id = (long) tableModel.getValueAt(row, 0);
        return main.formuleService.findById(id).orElse(null);
    }

    private void openForm(Formule existing) {
        FormuleForm form = new FormuleForm(
            (JFrame) SwingUtilities.getWindowAncestor(this), main, existing
        );
        form.setVisible(true);
        loadData();
    }

    private void editSelected() {
        Formule f = getSelected();
        if (f != null) openForm(f);
    }

    private void deleteSelected() {
        Formule f = getSelected();
        if (f == null) return;
        int c = JOptionPane.showConfirmDialog(this, "Delete formula: " + f.getName() + "?",
            "Confirm", JOptionPane.YES_NO_OPTION);
        if (c == JOptionPane.YES_OPTION) {
            main.formuleService.delete(f.getId());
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
