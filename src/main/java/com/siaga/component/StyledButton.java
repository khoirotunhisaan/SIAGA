package com.siaga.component;

import com.siaga.util.UIUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class StyledButton extends JButton {

    public enum Type { PRIMARY, SECONDARY, DANGER, SUCCESS, GHOST }

    public StyledButton(String text, Type type) {
        super(text);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(true);
        setFont(UIUtil.FONT_BODY.deriveFont(Font.BOLD));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));

        Color base = colorFor(type);
        setBackground(base);
        setForeground(type == Type.GHOST ? UIUtil.PRIMARY : Color.WHITE);

        addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { setBackground(base.brighter()); }
            @Override public void mouseExited(MouseEvent e) { setBackground(base); }
        });
    }

    private Color colorFor(Type t) {
        return switch (t) {
            case PRIMARY -> UIUtil.PRIMARY;
            case SECONDARY -> UIUtil.SECONDARY;
            case DANGER -> UIUtil.DANGER;
            case SUCCESS -> UIUtil.SUCCESS;
            case GHOST -> new Color(0xE5, 0xEA, 0xF0);
        };
    }
}