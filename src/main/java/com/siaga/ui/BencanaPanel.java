package com.siaga.ui;

import com.siaga.model.Bencana;
import com.siaga.service.BencanaService;
import com.siaga.util.UIUtil;
import com.siaga.util.ValidationUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BencanaPanel extends JPanel {

    private final BencanaService service = new BencanaService();
    private final DefaultTableModel model;
    private final JTable table;
    private final JTextField searchField = new JTextField();
    private List<Bencana> data;

    public BencanaPanel() {
        setLayout(new BorderLayout(0, 14));
        setBackground(UIUtil.BACKGROUND);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header row
        JPanel header = new JPanel(new BorderLayout(10, 0));
        header.setOpaque(false);

        searchField.setPreferredSize(new Dimension(240, 34));
        searchField.putClientProperty("JTextField.placeholderText", "Cari lokasi/jenis...");
        searchField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) { filter(); }
        });
        header.add(searchField, BorderLayout.WEST);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setOpaque(false);
        JButton addBtn = new JButton("+ Tambah Kejadian");
        styleBtn(addBtn, UIUtil.SECONDARY);
        addBtn.addActionListener(e -> openForm(null));
        actions.add(addBtn);

        JButton editBtn = new JButton("Edit");
        styleBtn(editBtn, UIUtil.PRIMARY);
        editBtn.addActionListener(e -> {
            Bencana b = selected();
            if (b == null) { UIUtil.showError(this, "Pilih kejadian dulu"); return; }
            openForm(b);
        });
        actions.add(editBtn);

        JButton statusBtn = new JButton("Ubah Status");
        styleBtn(statusBtn, UIUtil.ACCENT);
        statusBtn.addActionListener(e -> ubahStatus());
        actions.add(statusBtn);

        JButton delBtn = new JButton("Hapus");
        styleBtn(delBtn, UIUtil.DANGER);
        delBtn.addActionListener(e -> hapus());
        actions.add(delBtn);

        header.add(actions, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        model = new DefaultTableModel(new Object[]{
            "ID","Jenis","Lokasi","Waktu","Keparahan","Skor Risiko","Status"
        }, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        UIUtil.styleTable(table);
        add(new JScrollPane(table), BorderLayout.CENTER);

        refresh();
    }

    private void styleBtn(JButton b, Color c) {
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setFont(UIUtil.FONT_BODY.deriveFont(Font.BOLD));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(8, 14, 8, 14));
    }

    private void refresh() {
        data = service.getAll();
        model.setRowCount(0);
        for (Bencana b : data) {
            model.addRow(new Object[]{
                b.getId(), b.getJenis(), b.getLokasi(), b.getWaktu(),
                b.getKeparahan(), String.format("%.1f", b.getSkorRisiko()), b.getStatus()
            });
        }
    }

    private void filter() {
        String q = searchField.getText().toLowerCase().trim();
        model.setRowCount(0);
        for (Bencana b : data) {
            if (q.isEmpty() || b.getLokasi().toLowerCase().contains(q)
                || b.getJenis().toLowerCase().contains(q)) {
                model.addRow(new Object[]{
                    b.getId(), b.getJenis(), b.getLokasi(), b.getWaktu(),
                    b.getKeparahan(), String.format("%.1f", b.getSkorRisiko()), b.getStatus()
                });
            }
        }
    }

    private Bencana selected() {
        int r = table.getSelectedRow();
        if (r < 0) return null;
        int id = (int) model.getValueAt(r, 0);
        return data.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }

    private void hapus() {
        Bencana b = selected();
        if (b == null) { UIUtil.showError(this, "Pilih kejadian dulu"); return; }
        if (UIUtil.confirmDelete(this, b.getJenis() + " di " + b.getLokasi())) {
            service.delete(b.getId());
            refresh();
            UIUtil.showInfo(this, "Data kejadian berhasil dihapus");
        }
    }

    private void ubahStatus() {
        Bencana b = selected();
        if (b == null) { UIUtil.showError(this, "Pilih kejadian dulu"); return; }
        String[] opts = {"AKTIF","DITANGANI","SELESAI"};
        String s = (String) JOptionPane.showInputDialog(this, "Pilih status baru:",
                "Ubah Status", JOptionPane.QUESTION_MESSAGE, null, opts, b.getStatus());
        if (s != null) {
            b.setStatus(s);
            service.update(b);
            refresh();
            UIUtil.showInfo(this, "Status kejadian diperbarui");
        }
    }

    private void openForm(Bencana existing) {
        BencanaFormDialog dlg = new BencanaFormDialog(
            SwingUtilities.getWindowAncestor(this), existing, service);
        dlg.setVisible(true);
        if (dlg.isSaved()) refresh();
    }
}