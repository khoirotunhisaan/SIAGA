package com.siaga.ui;

import com.siaga.component.StatCard;
import com.siaga.model.Bencana;
import com.siaga.model.Logistik;
import com.siaga.model.Posko;
import com.siaga.service.*;
import com.siaga.util.UIUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DashboardPanel extends JPanel {
    private final BencanaService bencanaService = new BencanaService();
    private final PoskoService poskoService = new PoskoService();
    private final RelawanService relawanService = new RelawanService();
    private final LogistikService logistikService = new LogistikService();
    private final KorbanService korbanService = new KorbanService();

    private final StatCard cardKejadian = new StatCard("Total Kejadian", "0", UIUtil.SECONDARY);
    private final StatCard cardAktif = new StatCard("Kejadian Aktif", "0", UIUtil.DANGER);
    private final StatCard cardPosko = new StatCard("Total Posko", "0", UIUtil.SUCCESS);
    private final StatCard cardRelawan = new StatCard("Total Relawan", "0", UIUtil.ACCENT);
    private final StatCard cardKorban = new StatCard("Korban Terdampak", "0", UIUtil.DANGER);
    private final StatCard cardLogistik = new StatCard("Total Stok Logistik", "0", UIUtil.SECONDARY);

    private final DefaultTableModel bencanaModel;
    private final DefaultTableModel logistikModel;

    public DashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(UIUtil.BACKGROUND);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);

        JPanel stats = new JPanel(new GridLayout(2, 3, 12, 12));
        stats.setOpaque(false);
        stats.add(cardKejadian);
        stats.add(cardAktif);
        stats.add(cardPosko);
        stats.add(cardRelawan);
        stats.add(cardKorban);
        stats.add(cardLogistik);
        stats.setMaximumSize(new Dimension(Integer.MAX_VALUE, 220));
        content.add(stats);
        content.add(Box.createVerticalStrut(20));

        JPanel tables = new JPanel(new GridLayout(1, 2, 14, 0));
        tables.setOpaque(false);
        tables.setMaximumSize(new Dimension(Integer.MAX_VALUE, 420));

        bencanaModel = new DefaultTableModel(new Object[]{"Jenis","Lokasi","Skor","Status"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        logistikModel = new DefaultTableModel(new Object[]{"Nama","Stok","Minimum","Status"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        tables.add(buildTableCard("Kejadian Terbaru", bencanaModel));
        tables.add(buildTableCard("Logistik Menipis", logistikModel));
        content.add(tables);

        add(content, BorderLayout.CENTER);
        refresh();
    }

    private JPanel buildTableCard(String title, DefaultTableModel model) {
        JPanel p = new JPanel(new BorderLayout(0, 8));
        p.setBackground(UIUtil.SURFACE);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0xE0, 0xE6, 0xEE), 1, true),
            new EmptyBorder(14, 14, 14, 14)
        ));
        JLabel t = new JLabel(title);
        t.setFont(UIUtil.FONT_HEADER);
        t.setForeground(UIUtil.PRIMARY);
        p.add(t, BorderLayout.NORTH);

        JTable table = new JTable(model);
        UIUtil.styleTable(table);
        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createLineBorder(new Color(0xEE, 0xF2, 0xF7)));
        p.add(sp, BorderLayout.CENTER);
        return p;
    }

    public void refresh() {
        cardKejadian.setValue(String.valueOf(bencanaService.countAll()));
        cardAktif.setValue(String.valueOf(bencanaService.countAktif()));
        cardPosko.setValue(String.valueOf(poskoService.countPosko()));
        cardRelawan.setValue(String.valueOf(relawanService.countAll()));
        cardKorban.setValue(String.valueOf(korbanService.countAll()));
        cardLogistik.setValue(String.valueOf(logistikService.totalStok()));

        bencanaModel.setRowCount(0);
        int limit = 0;
        for (Bencana b : bencanaService.getAll()) {
            if (limit++ >= 6) break;
            bencanaModel.addRow(new Object[]{
                b.getJenis(), b.getLokasi(),
                String.format("%.1f", b.getSkorRisiko()), b.getStatus()
            });
        }

        logistikModel.setRowCount(0);
        for (Logistik l : logistikService.findMenipis()) {
            logistikModel.addRow(new Object[]{
                l.getNama(), l.getStok() + " " + l.getSatuan(), l.getBatasMinimum(), "MENIPIS"
            });
        }
    }
}