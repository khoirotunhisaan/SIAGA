package com.siaga.ui;

import com.siaga.component.Sidebar;
import com.siaga.component.TopBar;
import com.siaga.util.UIUtil;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private final JPanel contentArea = new JPanel(new BorderLayout());
    private final TopBar topBar;
    private DashboardPanel dashboardPanel;

    public DashboardFrame(String user) {
        setTitle("SIAGA - Sistem Informasi Aksi dan Gerak Cepat Bencana");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1280, 800);
        setMinimumSize(new Dimension(1024, 640));
        setLocationRelativeTo(null);

        topBar = new TopBar(user);
        contentArea.setBackground(UIUtil.BACKGROUND);

        Sidebar sidebar = new Sidebar(this::navigate);
        sidebar.setActive("Dashboard");

        JPanel main = new JPanel(new BorderLayout());
        main.add(topBar, BorderLayout.NORTH);
        main.add(contentArea, BorderLayout.CENTER);

        add(sidebar, BorderLayout.WEST);
        add(main, BorderLayout.CENTER);

        navigate("Dashboard");
    }

    private void navigate(String menu) {
        topBar.setTitle(menu);
        contentArea.removeAll();
        JPanel panel = switch (menu) {
            case "Dashboard" -> dashboardPanel = new DashboardPanel();
            case "Kejadian Bencana" -> new BencanaPanel();
            case "Panduan Evakuasi" -> new EvakuasiPanel();
            case "Posko & Evakuasi" -> new PoskoPanel();
            case "Logistik" -> new LogistikPanel();
            case "Relawan" -> new RelawanPanel();
            case "Penugasan" -> new PenugasanPanel();
            case "Korban" -> new KorbanPanel();
            case "Laporan" -> new LaporanPanel();
            default -> new DashboardPanel();
        };
        contentArea.add(panel, BorderLayout.CENTER);
        contentArea.revalidate();
        contentArea.repaint();
    }
}