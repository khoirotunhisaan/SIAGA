package com.siaga.model;

public class Banjir extends Bencana {
    private double ketinggianAir; // meter

    public Banjir(int id, String lokasi, String waktu, int keparahan, String status, double ketinggianAir) {
        super(id, lokasi, waktu, keparahan, status);
        this.jenis = "Banjir";
        this.ketinggianAir = ketinggianAir;
        this.skorRisiko = hitungRisiko();
    }

    @Override
    public double hitungRisiko() {
        return (keparahan * 8) + (ketinggianAir * 6);
    }

    @Override
    public String panduanEvakuasi() {
        return """
            PANDUAN EVAKUASI BANJIR
            1. Matikan listrik dan gas sebelum mengungsi.
            2. Pindahkan barang berharga ke tempat yang lebih tinggi.
            3. Evakuasi ke tempat yang lebih tinggi dan aman.
            4. Jangan melewati arus air yang deras, bahkan dengan kendaraan.
            5. Hindari berjalan di dekat saluran air atau sungai.
            6. Bawa perlengkapan darurat dan obat-obatan pribadi.
            7. Ikuti arahan petugas dan jalur evakuasi resmi.
            """;
    }

    public double getKetinggianAir() { return ketinggianAir; }
    public void setKetinggianAir(double k) {
        this.ketinggianAir = k;
        this.skorRisiko = hitungRisiko();
    }
}