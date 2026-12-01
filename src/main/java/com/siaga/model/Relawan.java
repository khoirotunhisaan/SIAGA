package com.siaga.model;

public class Relawan extends Orang {
    private String keahlian;       // Medis, SAR, Dapur Umum, Logistik, Evakuasi, Lainnya
    private String ketersediaan;   // TERSEDIA, BERTUGAS, TIDAK_AKTIF

    public Relawan(int id, String nama, String kontak, String keahlian, String ketersediaan) {
        super(id, nama, kontak);
        this.keahlian = keahlian;
        this.ketersediaan = ketersediaan;
    }

    public String getKeahlian() { return keahlian; }
    public void setKeahlian(String keahlian) { this.keahlian = keahlian; }
    public String getKetersediaan() { return ketersediaan; }
    public void setKetersediaan(String ketersediaan) { this.ketersediaan = ketersediaan; }

    public boolean isTersedia() {
        return "TERSEDIA".equalsIgnoreCase(ketersediaan);
    }

    @Override
    public String toString() {
        return nama + " (" + keahlian + ")";
    }
}