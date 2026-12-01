package com.siaga.component;

import com.siaga.util.UIUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TopBar extends JPanel {
    private final JLabel titleLabel = new JLabel("Dashboard");
    private final JLabel userLabel;

    public TopBar(String user) {
        userLabel = new JLabel("👤 " + user);
        setLayout(new BorderLayout());
        setBackground(UIUtil.SURFACE);
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(0xE0, 0xE6, 0xEE)),
            new EmptyBorder(14, 22, 14, 22)
        ));
        setPreferredSize(new Dimension(0, 62));

        titleLabel.setFont(UIUtil.FONT_HEADER);
        titleLabel.setForeground(UIUtil.PRIMARY);
        add(titleLabel, BorderLayout.WEST);

        userLabel.setFont(UIUtil.FONT_BODY);
        userLabel.setForeground(UIUtil.PRIMARY);
        add(userLabel, BorderLayout.EAST);
    }

    public void setTitle(String t) { titleLabel.setText(t); }
}