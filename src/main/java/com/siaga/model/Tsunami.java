package com.siaga.model;

public class Tsunami extends Bencana {
    private double ketinggianGelombang; // meter

    public Tsunami(int id, String lokasi, String waktu, int keparahan, String status, double ketinggianGelombang) {
        super(id, lokasi, waktu, keparahan, status);
        this.jenis = "Tsunami";
        this.ketinggianGelombang = ketinggianGelombang;
        this.skorRisiko = hitungRisiko();
    }

    @Override
    public double hitungRisiko() {
        return (keparahan * 12) + (ketinggianGelombang * 4);
    }

    @Override
    public String panduanEvakuasi() {
        return """
            PANDUAN EVAKUASI TSUNAMI
            1. Segera menuju tempat tinggi minimal 30 meter di atas permukaan laut.
            2. Jauhi pantai dan sungai yang bermuara ke laut.
            3. Ikuti jalur evakuasi tsunami yang telah ditentukan.
            4. Jangan kembali ke pantai sebelum ada pengumuman resmi aman.
            5. Waspadai gelombang susulan yang bisa lebih besar.
            6. Jika terjebak, naiki bangunan bertingkat tinggi yang kokoh.
            7. Bawa air minum dan dokumen penting bila memungkinkan.
            """;
    }

    public double getKetinggianGelombang() { return ketinggianGelombang; }
    public void setKetinggianGelombang(double k) {
        this.ketinggianGelombang = k;
        this.skorRisiko = hitungRisiko();
    }
}