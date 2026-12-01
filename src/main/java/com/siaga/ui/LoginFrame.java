package com.siaga.ui;

import com.siaga.repository.UserRepository;
import com.siaga.util.UIUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final JTextField userField = new JTextField();
    private final JPasswordField passField = new JPasswordField();
    private final UserRepository userRepo = new UserRepository();

    public LoginFrame() {
        setTitle("SIAGA - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 560);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 2));

        // Brand panel
        JPanel brand = new JPanel();
        brand.setBackground(UIUtil.PRIMARY);
        brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));
        brand.setBorder(new EmptyBorder(60, 50, 60, 50));

        JLabel logo = new JLabel("SIAGA");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 48));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        brand.add(logo);

        JLabel sub = new JLabel("<html><body style='width:320px'>"
            + "Sistem Informasi Aksi dan Gerak Cepat Bencana<br><br>"
            + "Aplikasi koordinasi tanggap bencana untuk pengelolaan posko, logistik, "
            + "dan relawan secara cepat, terpadu, dan off-line.</body></html>");
        sub.setFont(UIUtil.FONT_BODY);
        sub.setForeground(new Color(0xD5, 0xDF, 0xE8));
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        brand.add(Box.createVerticalStrut(20));
        brand.add(sub);

        add(brand);

        // Form panel
        JPanel form = new JPanel();
        form.setBackground(UIUtil.BACKGROUND);
        form.setLayout(new GridBagLayout());
        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBackground(UIUtil.BACKGROUND);
        box.setBorder(new EmptyBorder(0, 50, 0, 50));
        box.setMaximumSize(new Dimension(360, 400));

        JLabel title = new JLabel("Masuk ke SIAGA");
        title.setFont(UIUtil.FONT_TITLE);
        title.setForeground(UIUtil.PRIMARY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        box.add(title);
        box.add(Box.createVerticalStrut(6));

        JLabel hint = new JLabel("Gunakan akun demo: admin / admin123");
        hint.setFont(UIUtil.FONT_SMALL);
        hint.setForeground(new Color(0x6B, 0x7A, 0x8C));
        hint.setAlignmentX(Component.LEFT_ALIGNMENT);
        box.add(hint);
        box.add(Box.createVerticalStrut(24));

        box.add(label("Username"));
        userField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        userField.setText("admin");
        box.add(userField);
        box.add(Box.createVerticalStrut(14));

        box.add(label("Password"));
        passField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        passField.setText("admin123");
        box.add(passField);
        box.add(Box.createVerticalStrut(24));

        JButton loginBtn = new JButton("Masuk");
        loginBtn.setBackground(UIUtil.SECONDARY);
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setFont(UIUtil.FONT_BODY.deriveFont(Font.BOLD));
        loginBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginBtn.addActionListener(e -> doLogin());
        box.add(loginBtn);

        form.add(box);
        add(form);

        getRootPane().setDefaultButton(loginBtn);
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(UIUtil.FONT_SMALL.deriveFont(Font.BOLD));
        l.setForeground(UIUtil.PRIMARY);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private void doLogin() {
        String u = userField.getText().trim();
        String p = new String(passField.getPassword()).trim();
        if (u.isEmpty() || p.isEmpty()) {
            UIUtil.showError(this, "Username dan password wajib diisi");
            return;
        }
        if (userRepo.authenticate(u, p)) {
            String nama = userRepo.getNamaLengkap(u);
            dispose();
            SwingUtilities.invokeLater(() -> new DashboardFrame(nama).setVisible(true));
        } else {
            UIUtil.showError(this, "Username atau password salah");
        }
    }
}