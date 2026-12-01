package com.siaga.ui;

import com.siaga.model.Logistik;
import com.siaga.model.Posko;
import com.siaga.service.*;
import com.siaga.util.UIUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class LaporanPanel extends JPanel {

    private final BencanaService bencanaService = new BencanaService();
    private final KorbanService korbanService = new KorbanService();
    private final RelawanService relawanService = new RelawanService();
    private final LogistikService logistikService = new LogistikService();
    private final PoskoService poskoService = new PoskoService();
    private final PenugasanService penugasanService = new PenugasanService();

    private final JTextArea area = new JTextArea();

    public LaporanPanel() {
        setLayout(new BorderLayout(0, 14));
        setBackground(UIUtil.BACKGROUND);
        setBorder(new EmptyBorder(20,20,20,20));

        JPanel header = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        header.setOpaque(false);
        JButton refresh = btn("Refresh", UIUtil.PRIMARY);
        refresh.addActionListener(e -> refresh());
        JButton export = btn("Export CSV", UIUtil.SUCCESS);
        export.addActionListener(e -> exportCSV());
        header.add(refresh); header.add(export);
        add(header, BorderLayout.NORTH);

        area.setEditable(false);
        area.setFont(new Font("Consolas", Font.PLAIN, 13));
        area.setBackground(UIUtil.SURFACE);
        area.setBorder(new EmptyBorder(14,14,14,14));
        add(new JScrollPane(area), BorderLayout.CENTER);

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
        StringBuilder sb = new StringBuilder();
        sb.append("========== LAPORAN RINGKAS SIAGA ==========\n\n");
        sb.append("REKAP KEJADIAN BENCANA\n");
        sb.append("-------------------------------------------\n");
        sb.append(String.format("Total Kejadian    : %d%n", bencanaService.countAll()));
        sb.append(String.format("Kejadian Aktif    : %d%n", bencanaService.countAktif()));
        sb.append("\nREKAP KORBAN\n-------------------------------------------\n");
        sb.append(String.format("Total Korban      : %d%n", korbanService.countAll()));
        sb.append("\nREKAP RELAWAN\n-------------------------------------------\n");
        sb.append(String.format("Total Relawan     : %d%n", relawanService.countAll()));
        sb.append("\nREKAP LOGISTIK\n-------------------------------------------\n");
        sb.append(String.format("Total Stok        : %d%n", logistikService.totalStok()));
        sb.append(String.format("Item Menipis      : %d%n", logistikService.findMenipis().size()));
        sb.append("\nREKAP POSKO\n-------------------------------------------\n");
        sb.append(String.format("Total Posko       : %d%n", poskoService.countPosko()));
        sb.append(String.format("Total Penghuni    : %d%n", poskoService.sumPenghuni()));
        sb.append("\nREKAP PENUGASAN\n-------------------------------------------\n");
        sb.append(String.format("Total Penugasan   : %d%n", penugasanService.countAll()));
        sb.append("\n\nDaftar Posko:\n");
        for (Posko p : poskoService.getAllPosko()) {
            sb.append(String.format("  - %-20s %d/%d (%s)%n",
                p.getNama(), p.getJumlahPenghuni(), p.getKapasitas(), p.status()));
        }
        sb.append("\nDaftar Logistik Menipis:\n");
        for (Logistik l : logistikService.findMenipis()) {
            sb.append(String.format("  - %-20s %d/%d %s%n",
                l.getNama(), l.getStok(), l.getBatasMinimum(), l.getSatuan()));
        }
        area.setText(sb.toString());
    }

    private void exportCSV() {
        JFileChooser fc = new JFileChooser();
        fc.setSelectedFile(new File("siaga_laporan.csv"));
        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try (PrintWriter pw = new PrintWriter(new FileWriter(fc.getSelectedFile()))) {
            pw.println("Laporan,Ringkasan");
            pw.println("Total Kejadian," + bencanaService.countAll());
            pw.println("Kejadian Aktif," + bencanaService.countAktif());
            pw.println("Total Korban," + korbanService.countAll());
            pw.println("Total Relawan," + relawanService.countAll());
            pw.println("Total Stok Logistik," + logistikService.totalStok());
            pw.println("Total Posko," + poskoService.countPosko());
            pw.println("Total Penugasan," + penugasanService.countAll());
            UIUtil.showInfo(this, "Laporan diekspor ke: " + fc.getSelectedFile().getAbsolutePath());
        } catch (IOException ex) {
            UIUtil.showError(this, "Gagal ekspor: " + ex.getMessage());
        }
    }
}