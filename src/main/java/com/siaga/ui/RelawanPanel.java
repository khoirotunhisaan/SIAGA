package com.siaga.ui;

import com.siaga.model.Relawan;
import com.siaga.service.RelawanService;
import com.siaga.util.UIUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class RelawanPanel extends JPanel {

    private final RelawanService service = new RelawanService();
    private final DefaultTableModel model;
    private final JTable table;
    private List<Relawan> data;

    public RelawanPanel() {
        setLayout(new BorderLayout(0, 14));
        setBackground(UIUtil.BACKGROUND);
        setBorder(new EmptyBorder(20,20,20,20));

        JPanel header = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        header.setOpaque(false);
        JButton add = btn("+ Tambah Relawan", UIUtil.SECONDARY);
        add.addActionListener(e -> tambah());
        JButton edit = btn("Edit", UIUtil.PRIMARY);
        edit.addActionListener(e -> edit());
        JButton del = btn("Hapus", UIUtil.DANGER);
        del.addActionListener(e -> hapus());
        header.add(add); header.add(edit); header.add(del);
        add(header, BorderLayout.NORTH);

        model = new DefaultTableModel(new Object[]{
            "ID","Nama","Kontak","Keahlian","Ketersediaan"
        }, 0) { public boolean isCellEditable(int r,int c){return false;} };
        table = new JTable(model);
        UIUtil.styleTable(table);
        add(new JScrollPane(table), BorderLayout.CENTER);
        refresh();
    }

    private JButton btn(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFocusPainted(false); b.setBorderPainted(false);
        b.setFont(UIUtil.FONT_BODY.deriveFont(Font.BOLD));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(8,14,8,14));
        return b;
    }

    private void refresh() {
        data = service.getAll();
        model.setRowCount(0);
        for (Relawan r : data) {
            model.addRow(new Object[]{
                r.getId(), r.getNama(), r.getKontak(), r.getKeahlian(), r.getKetersediaan()
            });
        }
    }

    private Relawan selected() {
        int r = table.getSelectedRow();
        if (r < 0) return null;
        int id = (int) model.getValueAt(r, 0);
        return data.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
    }

    private void tambah() {
        Relawan r = dialog(null);
        if (r != null) { service.create(r); refresh(); }
    }

    private void edit() {
        Relawan existing = selected();
        if (existing == null) { UIUtil.showError(this, "Pilih relawan dulu"); return; }
        Relawan r = dialog(existing);
        if (r != null) { r.setId(existing.getId()); service.update(r); refresh(); }
    }

    private void hapus() {
        Relawan r = selected();
        if (r == null) { UIUtil.showError(this, "Pilih relawan dulu"); return; }
        if (UIUtil.confirmDelete(this, r.getNama())) {
            service.delete(r.getId());
            refresh();
            UIUtil.showInfo(this, "Relawan dihapus");
        }
    }

    private Relawan dialog(Relawan existing) {
        JTextField nama = new JTextField(existing == null ? "" : existing.getNama());
        JTextField kontak = new JTextField(existing == null ? "" : existing.getKontak());
        JComboBox<String> keahlian = new JComboBox<>(
            new String[]{"Medis","SAR","Dapur Umum","Logistik","Evakuasi","Lainnya"});
        JComboBox<String> status = new JComboBox<>(
            new String[]{"TERSEDIA","BERTUGAS","TIDAK_AKTIF"});
        if (existing != null) {
            keahlian.setSelectedItem(existing.getKeahlian());
            status.setSelectedItem(existing.getKetersediaan());
        }
        Object[] form = {"Nama:", nama, "Kontak:", kontak, "Keahlian:", keahlian, "Ketersediaan:", status};
        if (JOptionPane.showConfirmDialog(this, form,
            existing == null ? "Tambah Relawan" : "Edit Relawan",
            JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return null;
        if (nama.getText().trim().isEmpty()) {
            UIUtil.showError(this, "Nama wajib diisi"); return null;
        }
        return new Relawan(0, nama.getText().trim(), kontak.getText().trim(),
            (String) keahlian.getSelectedItem(), (String) status.getSelectedItem());
    }
}