package com.siaga.ui;

import com.siaga.model.Logistik;
import com.siaga.service.LogistikService;
import com.siaga.util.UIUtil;
import com.siaga.util.ValidationUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LogistikPanel extends JPanel {

    private final LogistikService service = new LogistikService();
    private final DefaultTableModel model;
    private final JTable table;
    private List<Logistik> data;

    public LogistikPanel() {
        setLayout(new BorderLayout(0, 14));
        setBackground(UIUtil.BACKGROUND);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel header = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        header.setOpaque(false);
        JButton add = btn("+ Tambah Logistik", UIUtil.SECONDARY);
        add.addActionListener(e -> tambah());
        JButton plus = btn("+ Stok", UIUtil.SUCCESS);
        plus.addActionListener(e -> ubahStok(true));
        JButton minus = btn("- Stok", UIUtil.ACCENT);
        minus.addActionListener(e -> ubahStok(false));
        JButton edit = btn("Edit", UIUtil.PRIMARY);
        edit.addActionListener(e -> edit());
        JButton del = btn("Hapus", UIUtil.DANGER);
        del.addActionListener(e -> hapus());
        header.add(add); header.add(plus); header.add(minus); header.add(edit); header.add(del);
        add(header, BorderLayout.NORTH);

        model = new DefaultTableModel(new Object[]{
            "ID","Nama","Kategori","Stok","Minimum","Satuan","Status"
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
        for (Logistik l : data) {
            model.addRow(new Object[]{
                l.getId(), l.getNama(), l.getKategori(), l.getStok(),
                l.getBatasMinimum(), l.getSatuan(),
                l.isMenipis() ? "MENIPIS" : "OK"
            });
        }
    }

    private Logistik selected() {
        int r = table.getSelectedRow();
        if (r < 0) return null;
        int id = (int) model.getValueAt(r, 0);
        return data.stream().filter(l -> l.getId() == id).findFirst().orElse(null);
    }

    private void tambah() {
        JTextField nama = new JTextField();
        JTextField kategori = new JTextField();
        JTextField stok = new JTextField("0");
        JTextField min = new JTextField("10");
        JTextField satuan = new JTextField("unit");
        Object[] form = {"Nama:", nama, "Kategori:", kategori,
                         "Stok:", stok, "Batas Minimum:", min, "Satuan:", satuan};
        if (JOptionPane.showConfirmDialog(this, form, "Tambah Logistik",
                JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            try {
                Logistik l = new Logistik(0, nama.getText().trim(), kategori.getText().trim(),
                    ValidationUtil.parsePositiveInt(stok.getText(), "Stok"),
                    ValidationUtil.parsePositiveInt(min.getText(), "Batas Minimum"),
                    satuan.getText().trim());
                service.create(l);
                refresh();
                UIUtil.showInfo(this, "Logistik ditambahkan");
            } catch (Exception ex) { UIUtil.showError(this, ex.getMessage()); }
        }
    }

    private void edit() {
        Logistik l = selected();
        if (l == null) { UIUtil.showError(this, "Pilih logistik dulu"); return; }
        JTextField nama = new JTextField(l.getNama());
        JTextField kategori = new JTextField(l.getKategori());
        JTextField stok = new JTextField(String.valueOf(l.getStok()));
        JTextField min = new JTextField(String.valueOf(l.getBatasMinimum()));
        JTextField satuan = new JTextField(l.getSatuan());
        Object[] form = {"Nama:", nama, "Kategori:", kategori,
                         "Stok:", stok, "Batas Minimum:", min, "Satuan:", satuan};
        if (JOptionPane.showConfirmDialog(this, form, "Edit Logistik",
                JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            try {
                l.setNama(nama.getText().trim());
                l.setKategori(kategori.getText().trim());
                l.setStok(ValidationUtil.parsePositiveInt(stok.getText(), "Stok"));
                l.setBatasMinimum(ValidationUtil.parsePositiveInt(min.getText(), "Batas Minimum"));
                l.setSatuan(satuan.getText().trim());
                service.update(l);
                refresh();
                UIUtil.showInfo(this, "Logistik diperbarui");
            } catch (Exception ex) { UIUtil.showError(this, ex.getMessage()); }
        }
    }

    private void ubahStok(boolean tambah) {
        Logistik l = selected();
        if (l == null) { UIUtil.showError(this, "Pilih logistik dulu"); return; }
        String input = JOptionPane.showInputDialog(this,
            (tambah ? "Tambah" : "Kurangi") + " stok " + l.getNama() + ":");
        if (input == null) return;
        try {
            int jumlah = ValidationUtil.parsePositiveInt(input, "Jumlah");
            if (jumlah <= 0) throw new IllegalArgumentException("Jumlah harus > 0");
            if (tambah) service.tambahStok(l.getId(), jumlah);
            else service.kurangiStok(l.getId(), jumlah);
            refresh();
            UIUtil.showInfo(this, "Stok diperbarui");
        } catch (Exception ex) { UIUtil.showError(this, ex.getMessage()); }
    }

    private void hapus() {
        Logistik l = selected();
        if (l == null) { UIUtil.showError(this, "Pilih logistik dulu"); return; }
        if (UIUtil.confirmDelete(this, l.getNama())) {
            service.delete(l.getId());
            refresh();
            UIUtil.showInfo(this, "Logistik dihapus");
        }
    }
}