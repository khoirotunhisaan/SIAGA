package com.siaga;

import com.siaga.database.DatabaseInitializer;
import com.siaga.ui.LoginFrame;
import com.siaga.util.UIUtil;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            UIUtil.applyGlobalLook();
            DatabaseInitializer.initialize();
            new LoginFrame().setVisible(true);
        });
    }
}