package com.siaga.model;

public class Korban extends Orang {
    private String lokasi;
    private String kondisi;      // Ringan, Sedang, Berat, Kritis
    private String kebutuhan;
    private String statusPenanganan; // BELUM, PROSES, SELESAI

    public Korban(int id, String nama, String kontak, String lokasi,
                  String kondisi, String kebutuhan, String statusPenanganan) {
        super(id, nama, kontak);
        this.lokasi = lokasi;
        this.kondisi = kondisi;
        this.kebutuhan = kebutuhan;
        this.statusPenanganan = statusPenanganan;
    }

    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }
    public String getKondisi() { return kondisi; }
    public void setKondisi(String kondisi) { this.kondisi = kondisi; }
    public String getKebutuhan() { return kebutuhan; }
    public void setKebutuhan(String kebutuhan) { this.kebutuhan = kebutuhan; }
    public String getStatusPenanganan() { return statusPenanganan; }
    public void setStatusPenanganan(String s) { this.statusPenanganan = s; }

    @Override
    public String toString() {
        return nama + " (" + kondisi + ")";
    }
}