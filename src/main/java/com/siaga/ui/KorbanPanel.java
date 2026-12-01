package com.siaga.ui;

import com.siaga.model.Korban;
import com.siaga.service.KorbanService;
import com.siaga.util.UIUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class KorbanPanel extends JPanel {

    private final KorbanService service = new KorbanService();
    private final DefaultTableModel model;
    private final JTable table;
    private List<Korban> data;

    public KorbanPanel() {
        setLayout(new BorderLayout(0, 14));
        setBackground(UIUtil.BACKGROUND);
        setBorder(new EmptyBorder(20,20,20,20));

        JPanel header = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        header.setOpaque(false);
        JButton add = btn("+ Tambah Korban", UIUtil.SECONDARY);
        add.addActionListener(e -> tambah());
        JButton edit = btn("Edit", UIUtil.PRIMARY);
        edit.addActionListener(e -> edit());
        JButton del = btn("Hapus", UIUtil.DANGER);
        del.addActionListener(e -> hapus());
        header.add(add); header.add(edit); header.add(del);
        add(header, BorderLayout.NORTH);

        model = new DefaultTableModel(new Object[]{
            "ID","Nama","Kontak","Lokasi","Kondisi","Kebutuhan","Status"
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
        for (Korban k : data) {
            model.addRow(new Object[]{
                k.getId(), k.getNama(), k.getKontak(), k.getLokasi(),
                k.getKondisi(), k.getKebutuhan(), k.getStatusPenanganan()
            });
        }
    }

    private Korban selected() {
        int r = table.getSelectedRow();
        if (r < 0) return null;
        int id = (int) model.getValueAt(r, 0);
        return data.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
    }

    private void tambah() {
        Korban k = dialog(null);
        if (k != null) { service.create(k); refresh(); }
    }

    private void edit() {
        Korban existing = selected();
        if (existing == null) { UIUtil.showError(this, "Pilih korban dulu"); return; }
        Korban k = dialog(existing);
        if (k != null) { k.setId(existing.getId()); service.update(k); refresh(); }
    }

    private void hapus() {
        Korban k = selected();
        if (k == null) { UIUtil.showError(this, "Pilih korban dulu"); return; }
        if (UIUtil.confirmDelete(this, k.getNama())) {
            service.delete(k.getId());
            refresh();
            UIUtil.showInfo(this, "Data korban dihapus");
        }
    }

    private Korban dialog(Korban existing) {
        JTextField nama = new JTextField(existing == null ? "" : existing.getNama());
        JTextField kontak = new JTextField(existing == null ? "" : existing.getKontak());
        JTextField lokasi = new JTextField(existing == null ? "" : existing.getLokasi());
        JComboBox<String> kondisi = new JComboBox<>(
            new String[]{"Ringan","Sedang","Berat","Kritis"});
        JTextField kebutuhan = new JTextField(existing == null ? "" : existing.getKebutuhan());
        JComboBox<String> status = new JComboBox<>(
            new String[]{"BELUM","PROSES","SELESAI"});
        if (existing != null) {
            kondisi.setSelectedItem(existing.getKondisi());
            status.setSelectedItem(existing.getStatusPenanganan());
        }
        Object[] form = {"Nama:", nama, "Kontak:", kontak, "Lokasi:", lokasi,
            "Kondisi:", kondisi, "Kebutuhan:", kebutuhan, "Status:", status};
        if (JOptionPane.showConfirmDialog(this, form,
            existing == null ? "Tambah Korban" : "Edit Korban",
            JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return null;
        if (nama.getText().trim().isEmpty()) {
            UIUtil.showError(this, "Nama wajib diisi"); return null;
        }
        return new Korban(0, nama.getText().trim(), kontak.getText().trim(),
            lokasi.getText().trim(), (String) kondisi.getSelectedItem(),
            kebutuhan.getText().trim(), (String) status.getSelectedItem());
    }
}