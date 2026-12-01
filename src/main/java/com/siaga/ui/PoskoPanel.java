package com.siaga.ui;

import com.siaga.model.Posko;
import com.siaga.model.TempatEvakuasi;
import com.siaga.service.PoskoService;
import com.siaga.util.UIUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PoskoPanel extends JPanel {

    private final PoskoService service = new PoskoService();
    private final DefaultTableModel poskoModel;
    private final DefaultTableModel evakModel;
    private final JTable poskoTable;
    private final JTable evakTable;

    public PoskoPanel() {
        setLayout(new GridLayout(1, 2, 14, 0));
        setBackground(UIUtil.BACKGROUND);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        poskoModel = new DefaultTableModel(new Object[]{
            "ID","Nama","Kapasitas","Penghuni","Sisa","Status"
        }, 0) { public boolean isCellEditable(int r,int c){return false;} };
        poskoTable = new JTable(poskoModel);
        UIUtil.styleTable(poskoTable);
        add(buildCard("Posko", poskoModel, poskoTable, true));

        evakModel = new DefaultTableModel(new Object[]{
            "ID","Nama","Kapasitas","Penghuni","Sisa","Status"
        }, 0) { public boolean isCellEditable(int r,int c){return false;} };
        evakTable = new JTable(evakModel);
        UIUtil.styleTable(evakTable);
        add(buildCard("Tempat Evakuasi", evakModel, evakTable, false));

        refresh();
    }

    private JPanel buildCard(String title, DefaultTableModel model, JTable table, boolean isPosko) {
        JPanel p = new JPanel(new BorderLayout(0, 10));
        p.setBackground(UIUtil.SURFACE);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0xE0,0xE6,0xEE),1,true),
            new EmptyBorder(14,14,14,14)));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel t = new JLabel(title);
        t.setFont(UIUtil.FONT_HEADER);
        t.setForeground(UIUtil.PRIMARY);
        header.add(t, BorderLayout.WEST);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        btns.setOpaque(false);
        JButton add = smallBtn("+ Tambah", UIUtil.SECONDARY);
        add.addActionListener(e -> { if (isPosko) tambahPosko(); else tambahEvak(); });
        JButton edit = smallBtn("Edit", UIUtil.PRIMARY);
        edit.addActionListener(e -> { if (isPosko) editPosko(); else editEvak(); });
        JButton del = smallBtn("Hapus", UIUtil.DANGER);
        del.addActionListener(e -> { if (isPosko) hapusPosko(); else hapusEvak(); });
        btns.add(add); btns.add(edit); btns.add(del);
        header.add(btns, BorderLayout.EAST);
        p.add(header, BorderLayout.NORTH);

        p.add(new JScrollPane(table), BorderLayout.CENTER);
        return p;
    }

    private JButton smallBtn(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFocusPainted(false); b.setBorderPainted(false);
        b.setFont(UIUtil.FONT_SMALL.deriveFont(Font.BOLD));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(6, 10, 6, 10));
        return b;
    }

    private void refresh() {
        poskoModel.setRowCount(0);
        for (Posko p : service.getAllPosko()) {
            poskoModel.addRow(new Object[]{
                p.getId(), p.getNama(), p.getKapasitas(), p.getJumlahPenghuni(),
                p.getSisaKapasitas(), p.status()
            });
        }
        evakModel.setRowCount(0);
        for (TempatEvakuasi t : service.getAllEvakuasi()) {
            evakModel.addRow(new Object[]{
                t.getId(), t.getNama(), t.getKapasitas(), t.getJumlahPenghuni(),
                t.getSisaKapasitas(), t.status()
            });
        }
    }

    // ---- Posko ----
    private void tambahPosko() {
        Posko p = showPoskoDialog(null);
        if (p != null) { service.createPosko(p); refresh(); }
    }

    private void editPosko() {
        int r = poskoTable.getSelectedRow();
        if (r < 0) { UIUtil.showError(this, "Pilih posko dulu"); return; }
        int id = (int) poskoModel.getValueAt(r, 0);
        Posko existing = service.getAllPosko().stream()
            .filter(x -> x.getId() == id).findFirst().orElse(null);
        if (existing == null) return;
        Posko p = showPoskoDialog(existing);
        if (p != null) { p.setId(id); service.updatePosko(p); refresh(); }
    }

    private void hapusPosko() {
        int r = poskoTable.getSelectedRow();
        if (r < 0) { UIUtil.showError(this, "Pilih posko dulu"); return; }
        int id = (int) poskoModel.getValueAt(r, 0);
        if (UIUtil.confirmDelete(this, "posko ini")) {
            service.deletePosko(id);
            refresh();
            UIUtil.showInfo(this, "Posko dihapus");
        }
    }

    private Posko showPoskoDialog(Posko existing) {
        JTextField nama = new JTextField(existing == null ? "" : existing.getNama());
        JTextField alamat = new JTextField(existing == null ? "" : existing.getAlamat());
        JTextField kap = new JTextField(existing == null ? "100" : String.valueOf(existing.getKapasitas()));
        JTextField penghuni = new JTextField(existing == null ? "0" : String.valueOf(existing.getJumlahPenghuni()));
        JTextField pj = new JTextField(existing == null ? "" : existing.getPenanggungJawab());

        Object[] form = {
            "Nama:", nama, "Alamat:", alamat,
            "Kapasitas:", kap, "Jumlah Penghuni:", penghuni,
            "Penanggung Jawab:", pj
        };
        int r = JOptionPane.showConfirmDialog(this, form,
            existing == null ? "Tambah Posko" : "Edit Posko",
            JOptionPane.OK_CANCEL_OPTION);
        if (r != JOptionPane.OK_OPTION) return null;
        try {
            int cap = Integer.parseInt(kap.getText().trim());
            int pen = Integer.parseInt(penghuni.getText().trim());
            return new Posko(0, nama.getText().trim(), alamat.getText().trim(),
                cap, pen, 0, 0, pj.getText().trim());
        } catch (Exception ex) {
            UIUtil.showError(this, "Input tidak valid: " + ex.getMessage());
            return null;
        }
    }

    // ---- Tempat Evakuasi ----
    private void tambahEvak() {
        TempatEvakuasi t = showEvakDialog(null);
        if (t != null) { service.createEvakuasi(t); refresh(); }
    }

    private void editEvak() {
        int r = evakTable.getSelectedRow();
        if (r < 0) { UIUtil.showError(this, "Pilih tempat evakuasi dulu"); return; }
        int id = (int) evakModel.getValueAt(r, 0);
        TempatEvakuasi existing = service.getAllEvakuasi().stream()
            .filter(x -> x.getId() == id).findFirst().orElse(null);
        if (existing == null) return;
        TempatEvakuasi t = showEvakDialog(existing);
        if (t != null) { t.setId(id); service.updateEvakuasi(t); refresh(); }
    }

    private void hapusEvak() {
        int r = evakTable.getSelectedRow();
        if (r < 0) { UIUtil.showError(this, "Pilih tempat evakuasi dulu"); return; }
        int id = (int) evakModel.getValueAt(r, 0);
        if (UIUtil.confirmDelete(this, "tempat evakuasi ini")) {
            service.deleteEvakuasi(id);
            refresh();
            UIUtil.showInfo(this, "Tempat evakuasi dihapus");
        }
    }

    private TempatEvakuasi showEvakDialog(TempatEvakuasi existing) {
        JTextField nama = new JTextField(existing == null ? "" : existing.getNama());
        JTextField alamat = new JTextField(existing == null ? "" : existing.getAlamat());
        JTextField kap = new JTextField(existing == null ? "200" : String.valueOf(existing.getKapasitas()));
        JTextField penghuni = new JTextField(existing == null ? "0" : String.valueOf(existing.getJumlahPenghuni()));
        JComboBox<String> status = new JComboBox<>(new String[]{"AMAN","WASPADA","TIDAK_AMAN"});
        if (existing != null) status.setSelectedItem(existing.getStatusKeamanan());

        Object[] form = {
            "Nama:", nama, "Alamat:", alamat,
            "Kapasitas:", kap, "Jumlah Penghuni:", penghuni,
            "Status Keamanan:", status
        };
        int r = JOptionPane.showConfirmDialog(this, form,
            existing == null ? "Tambah Tempat Evakuasi" : "Edit Tempat Evakuasi",
            JOptionPane.OK_CANCEL_OPTION);
        if (r != JOptionPane.OK_OPTION) return null;
        try {
            int cap = Integer.parseInt(kap.getText().trim());
            int pen = Integer.parseInt(penghuni.getText().trim());
            return new TempatEvakuasi(0, nama.getText().trim(), alamat.getText().trim(),
                cap, pen, 0, 0, (String) status.getSelectedItem());
        } catch (Exception ex) {
            UIUtil.showError(this, "Input tidak valid: " + ex.getMessage());
            return null;
        }
    }
}