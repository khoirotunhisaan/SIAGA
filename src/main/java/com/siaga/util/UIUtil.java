package com.siaga.util;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;

public final class UIUtil {
    private UIUtil() {}

    public static final Color PRIMARY = new Color(0x17, 0x3B, 0x57);
    public static final Color SECONDARY = new Color(0x28, 0x78, 0xA5);
    public static final Color BACKGROUND = new Color(0xF5, 0xF7, 0xFA);
    public static final Color SURFACE = Color.WHITE;
    public static final Color ACCENT = new Color(0xF2, 0xA6, 0x5A);
    public static final Color DANGER = new Color(0xE4, 0x5B, 0x5B);
    public static final Color SUCCESS = new Color(0x3D, 0x99, 0x70);

    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 15);
    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 11);

    public static void styleTable(JTable table) {
        table.setFont(FONT_BODY);
        table.setRowHeight(32);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(0xE3, 0xEF, 0xF7));
        table.setSelectionForeground(PRIMARY);

        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_HEADER);
        header.setBackground(SECONDARY);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 36));

        DefaultTableCellRenderer cr = new DefaultTableCellRenderer();
        cr.setBorder(new EmptyBorder(0, 10, 0, 10));
        table.setDefaultRenderer(Object.class, cr);
    }

    public static void showInfo(Component parent, String msg) {
        JOptionPane.showMessageDialog(parent, msg, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void showError(Component parent, String msg) {
        JOptionPane.showMessageDialog(parent, msg, "Kesalahan", JOptionPane.ERROR_MESSAGE);
    }

    public static boolean confirmDelete(Component parent, String item) {
        int r = JOptionPane.showConfirmDialog(parent,
            "Yakin ingin menghapus " + item + "?", "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        return r == JOptionPane.YES_OPTION;
    }

    public static void applyGlobalLook() {
        UIManager.put("OptionPane.messageFont", FONT_BODY);
        UIManager.put("Button.font", FONT_BODY);
        UIManager.put("Label.font", FONT_BODY);
        UIManager.put("TextField.font", FONT_BODY);
        UIManager.put("ComboBox.font", FONT_BODY);
    }
}