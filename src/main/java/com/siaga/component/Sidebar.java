package com.siaga.component;

import com.siaga.util.UIUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

public class Sidebar extends JPanel {
    private final Map<String, JButton> buttons = new LinkedHashMap<>();
    private final Consumer<String> onNavigate;
    private String active;

    public Sidebar(Consumer<String> onNavigate) {
        this.onNavigate = onNavigate;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UIUtil.PRIMARY);
        setPreferredSize(new Dimension(220, 0));
        setBorder(new EmptyBorder(20, 14, 20, 14));

        JLabel logo = new JLabel("SIAGA");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(logo);

        JLabel sub = new JLabel("Tanggap Bencana");
        sub.setFont(UIUtil.FONT_SMALL);
        sub.setForeground(new Color(0xB8, 0xCB, 0xDD));
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(sub);
        add(Box.createVerticalStrut(28));

        addMenu("Dashboard");
        addMenu("Kejadian Bencana");
        addMenu("Panduan Evakuasi");
        addMenu("Posko & Evakuasi");
        addMenu("Logistik");
        addMenu("Relawan");
        addMenu("Penugasan");
        addMenu("Korban");
        addMenu("Laporan");

        add(Box.createVerticalGlue());

        JLabel foot = new JLabel("v1.0 • PBO UNSYIAH");
        foot.setFont(UIUtil.FONT_SMALL);
        foot.setForeground(new Color(0xB8, 0xCB, 0xDD));
        foot.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(foot);
    }

    private void addMenu(String label) {
        JButton b = new JButton(label);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setBorder(new EmptyBorder(10, 14, 10, 14));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setFont(UIUtil.FONT_BODY.deriveFont(Font.BOLD));
        b.setForeground(new Color(0xD5, 0xDF, 0xE8));
        b.setBackground(UIUtil.PRIMARY);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.addActionListener(e -> {
            setActive(label);
            onNavigate.accept(label);
        });
        buttons.put(label, b);
        add(b);
        add(Box.createVerticalStrut(2));
    }

    public void setActive(String label) {
        active = label;
        for (var e : buttons.entrySet()) {
            boolean on = e.getKey().equals(label);
            e.getValue().setBackground(on ? UIUtil.SECONDARY : UIUtil.PRIMARY);
            e.getValue().setForeground(on ? Color.WHITE : new Color(0xD5, 0xDF, 0xE8));
        }
    }

    public String getActive() { return active; }
}