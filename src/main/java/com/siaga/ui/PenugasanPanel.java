package com.siaga.ui;

import com.siaga.model.*;
import com.siaga.service.*;
import com.siaga.util.DateUtil;
import com.siaga.util.UIUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PenugasanPanel extends JPanel {

    private final PenugasanService service = new PenugasanService();
    private final RelawanService relawanService = new RelawanService();
    private final PoskoService poskoService = new PoskoService();
    private final BencanaService bencanaService = new BencanaService();

    private final DefaultTableModel model;
    private final JTable table;
    private List<Penugasan> data;

    public PenugasanPanel() {
        setLayout(new BorderLayout(0, 14));
        setBackground(UIUtil.BACKGROUND);
        setBorder(new EmptyBorder(20,20,20,20));

        JPanel header = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        header.setOpaque(false);
        JButton add = btn("+ Buat Penugasan", UIUtil.SECONDARY);
        add.addActionListener(e -> tambah());
        JButton update = btn("Ubah Status", UIUtil.ACCENT);
        update.addActionListener(e -> ubahStatus());
        JButton del = btn("Hapus", UIUtil.DANGER);
        del.addActionListener(e -> hapus());
        header.add(add); header.add(update); header.add(del);
        add(header, BorderLayout.NORTH);

        model = new DefaultTableModel(new Object[]{
            "ID","Relawan","Posko","Bencana","Status","Tanggal"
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
        for (Penugasan p : data) {
            model.addRow(new Object[]{
                p.getId(), p.getRelawanNama(), p.getPoskoNama(),
                p.getBencanaJenis() == null ? "-" : p.getBencanaJenis(),
                p.getStatus(), p.getTanggal()
            });
        }
    }

    private void tambah() {
        List<Relawan> relawanList = relawanService.getAll().stream()
            .filter(r -> r.isTersedia()).toList();
        List<Posko> poskoList = poskoService.getAllPosko();
        List<Bencana> bencanaList = bencanaService.getAll();

        if (relawanList.isEmpty() || poskoList.isEmpty()) {
            UIUtil.showError(this, "Relawan tersedia / posko kosong");
            return;
        }

        JComboBox<Relawan> relawanBox = new JComboBox<>(relawanList.toArray(new Relawan[0]));
        JComboBox<Posko> poskoBox = new JComboBox<>(poskoList.toArray(new Posko[0]));
        JComboBox<String> bencanaBox = new JComboBox<>();
        bencanaBox.addItem("-");
        for (Bencana b : bencanaList) bencanaBox.addItem(b.getId() + " - " + b.getJenis());

        Object[] form = {"Relawan:", relawanBox, "Posko:", poskoBox, "Bencana:", bencanaBox};
        if (JOptionPane.showConfirmDialog(this, form, "Buat Penugasan",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;

        try {
            Relawan r = (Relawan) relawanBox.getSelectedItem();
            Posko p = (Posko) poskoBox.getSelectedItem();
            Integer bencanaId = null;
            String bencanaStr = (String) bencanaBox.getSelectedItem();
            if (!"-".equals(bencanaStr)) bencanaId = Integer.parseInt(bencanaStr.split(" - ")[0]);

            Penugasan tugas = new Penugasan(0, r.getId(), r.getNama(), p.getId(), p.getNama(),
                bencanaId, null, "MENUNGGU", DateUtil.today());
            service.create(tugas);
            refresh();
            UIUtil.showInfo(this, "Penugasan dibuat");
        } catch (Exception ex) { UIUtil.showError(this, ex.getMessage()); }
    }

    private void ubahStatus() {
        int r = table.getSelectedRow();
        if (r < 0) { UIUtil.showError(this, "Pilih penugasan dulu"); return; }
        int id = (int) model.getValueAt(r, 0);
        String[] opts = {"MENUNGGU","BERTUGAS","SELESAI"};
        String s = (String) JOptionPane.showInputDialog(this, "Pilih status:",
            "Ubah Status Penugasan", JOptionPane.QUESTION_MESSAGE, null, opts,
            model.getValueAt(r, 4));
        if (s != null) {
            service.updateStatus(id, s);
            refresh();
            UIUtil.showInfo(this, "Status diperbarui");
        }
    }

    private void hapus() {
        int r = table.getSelectedRow();
        if (r < 0) { UIUtil.showError(this, "Pilih penugasan dulu"); return; }
        int id = (int) model.getValueAt(r, 0);
        if (UIUtil.confirmDelete(this, "penugasan ini")) {
            service.delete(id);
            refresh();
            UIUtil.showInfo(this, "Penugasan dihapus");
        }
    }
}