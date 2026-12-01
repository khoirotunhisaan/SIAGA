package com.siaga.ui;

import com.siaga.model.*;
import com.siaga.service.BencanaService;
import com.siaga.util.UIUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class EvakuasiPanel extends JPanel {

    private final JTextArea display = new JTextArea();
    private final BencanaService bencanaService = new BencanaService();

    public EvakuasiPanel() {
        setLayout(new BorderLayout(0, 14));
        setBackground(UIUtil.BACKGROUND);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        top.setOpaque(false);
        JLabel lbl = new JLabel("Pilih jenis bencana:");
        lbl.setFont(UIUtil.FONT_BODY);
        top.add(lbl);

        String[] jenis = {"Gempa Bumi","Tsunami","Banjir","Tanah Longsor"};
        JComboBox<String> box = new JComboBox<>(jenis);
        box.setPreferredSize(new Dimension(200, 34));
        box.addActionListener(e -> tampilkan((String) box.getSelectedItem()));
        top.add(box);
        add(top, BorderLayout.NORTH);

        display.setEditable(false);
        display.setFont(UIUtil.FONT_BODY);
        display.setLineWrap(true);
        display.setWrapStyleWord(true);
        display.setBorder(new EmptyBorder(16, 16, 16, 16));
        display.setBackground(UIUtil.SURFACE);

        add(new JScrollPane(display), BorderLayout.CENTER);

        JLabel warn = new JLabel("<html><i><font color='#E45B5B'>⚠ Panduan ini bersifat simulasi dan bukan pengganti instruksi petugas berwenang.</font></i></html>");
        warn.setBorder(new EmptyBorder(8, 0, 0, 0));
        add(warn, BorderLayout.SOUTH);

        tampilkan("Gempa Bumi");
    }

    private void tampilkan(String jenis) {
        // POLIMORFISME: objek Bencana memanggil panduanEvakuasi() milik turunannya
        Bencana b = switch (jenis) {
            case "Gempa Bumi" -> new Gempa(0,"","",1,"AKTIF",0);
            case "Tsunami" -> new Tsunami(0,"","",1,"AKTIF",0);
            case "Banjir" -> new Banjir(0,"","",1,"AKTIF",0);
            case "Tanah Longsor" -> new Longsor(0,"","",1,"AKTIF",0);
            default -> throw new IllegalArgumentException();
        };
        display.setText(b.panduanEvakuasi());
        display.setCaretPosition(0);
    }
}