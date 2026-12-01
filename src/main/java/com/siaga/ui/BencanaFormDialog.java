package com.siaga.ui;

import com.siaga.model.Bencana;
import com.siaga.service.BencanaService;
import com.siaga.util.DateUtil;
import com.siaga.util.UIUtil;
import com.siaga.util.ValidationUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class BencanaFormDialog extends JDialog {

    private final BencanaService service;
    private final Bencana existing;
    private boolean saved = false;

    private final JComboBox<String> jenisBox = new JComboBox<>(
        new String[]{"Gempa Bumi","Tsunami","Banjir","Tanah Longsor"});
    private final JTextField lokasiField = new JTextField();
    private final JTextField waktuField = new JTextField(DateUtil.now());
    private final JTextField keparahanField = new JTextField("3");
    private final JTextField parameterField = new JTextField("0");
    private final JComboBox<String> statusBox = new JComboBox<>(
        new String[]{"AKTIF","DITANGANI","SELESAI"});
    private final JLabel paramLabel = new JLabel("Parameter (Magnitudo):");

    public BencanaFormDialog(Window owner, Bencana existing, BencanaService service) {
        super(owner, existing == null ? "Tambah Kejadian Bencana" : "Edit Kejadian Bencana",
              ModalityType.APPLICATION_MODAL);
        this.existing = existing;
        this.service = service;
        buildUI();
        pack();
        setSize(460, getHeight());
        setLocationRelativeTo(owner);
        if (existing != null) fill(existing);
        jenisBox.addActionListener(e -> updateParamLabel());
        updateParamLabel();
    }

    private void buildUI() {
        JPanel form = new JPanel(new GridLayout(0, 1, 6, 6));
        form.setBorder(new EmptyBorder(20, 20, 10, 20));
        form.add(new JLabel("Jenis Bencana")); form.add(jenisBox);
        form.add(new JLabel("Lokasi")); form.add(lokasiField);
        form.add(new JLabel("Waktu (yyyy-MM-dd HH:mm)")); form.add(waktuField);
        form.add(new JLabel("Tingkat Keparahan (1-5)")); form.add(keparahanField);
        form.add(paramLabel); form.add(parameterField);
        form.add(new JLabel("Status")); form.add(statusBox);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancel = new JButton("Batal");
        cancel.addActionListener(e -> dispose());
        JButton save = new JButton("Simpan");
        save.setBackground(UIUtil.SECONDARY); save.setForeground(Color.WHITE);
        save.setFocusPainted(false); save.setBorderPainted(false);
        save.addActionListener(e -> save());
        bottom.add(cancel); bottom.add(save);

        setLayout(new BorderLayout());
        add(form, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }

    private void updateParamLabel() {
        String jenis = (String) jenisBox.getSelectedItem();
        String label = switch (jenis) {
            case "Gempa Bumi" -> "Magnitudo (SR):";
            case "Tsunami" -> "Ketinggian Gelombang (m):";
            case "Banjir" -> "Ketinggian Air (m):";
            case "Tanah Longsor" -> "Volume Material (m3):";
            default -> "Parameter:";
        };
        paramLabel.setText(label);
    }

    private void fill(Bencana b) {
        jenisBox.setSelectedItem(b.getJenis());
        lokasiField.setText(b.getLokasi());
        waktuField.setText(b.getWaktu());
        keparahanField.setText(String.valueOf(b.getKeparahan()));
        statusBox.setSelectedItem(b.getStatus());
        double p = 0;
        if (b instanceof com.siaga.model.Gempa g) p = g.getMagnitudo();
        else if (b instanceof com.siaga.model.Tsunami t) p = t.getKetinggianGelombang();
        else if (b instanceof com.siaga.model.Banjir j) p = j.getKetinggianAir();
        else if (b instanceof com.siaga.model.Longsor l) p = l.getVolumeMaterial();
        parameterField.setText(String.valueOf(p));
        jenisBox.setEnabled(false);
    }

    private void save() {
        try {
            String jenis = (String) jenisBox.getSelectedItem();
            String lokasi = lokasiField.getText().trim();
            String waktu = waktuField.getText().trim();
            if (ValidationUtil.isBlank(lokasi)) throw new IllegalArgumentException("Lokasi wajib diisi");
            if (ValidationUtil.isBlank(waktu)) throw new IllegalArgumentException("Waktu wajib diisi");

            int keparahan = ValidationUtil.parseKeparahan(keparahanField.getText());
            double param = ValidationUtil.parseDouble(parameterField.getText(), "Parameter");
            String status = (String) statusBox.getSelectedItem();

            if (existing == null) {
                service.create(jenis, lokasi, waktu, keparahan, status, param);
            } else {
                Bencana updated = service.build(jenis, lokasi, waktu, keparahan, status, param);
                updated.setId(existing.getId());
                service.update(updated);
            }
            saved = true;
            dispose();
        } catch (Exception ex) {
            UIUtil.showError(this, ex.getMessage());
        }
    }

    public boolean isSaved() { return saved; }
}