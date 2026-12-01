package com.siaga.component;

import com.siaga.util.UIUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class StatCard extends JPanel {
    private final JLabel valueLabel;

    public StatCard(String title, String value, Color accent) {
        setLayout(new BorderLayout(0, 8));
        setBackground(UIUtil.SURFACE);
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0xE0, 0xE6, 0xEE), 1, true),
            new EmptyBorder(16, 18, 16, 18)
        ));

        JPanel stripe = new JPanel();
        stripe.setBackground(accent);
        stripe.setPreferredSize(new Dimension(6, 0));
        add(stripe, BorderLayout.WEST);

        JLabel t = new JLabel(title);
        t.setFont(UIUtil.FONT_SMALL);
        t.setForeground(new Color(0x6B, 0x7A, 0x8C));

        valueLabel = new JLabel(value);
        valueLabel.setFont(UIUtil.FONT_TITLE);
        valueLabel.setForeground(UIUtil.PRIMARY);

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(0, 12, 0, 0));
        center.add(t, BorderLayout.NORTH);
        center.add(valueLabel, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);
    }

    public void setValue(String v) { valueLabel.setText(v); }
}