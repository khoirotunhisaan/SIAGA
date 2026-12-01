package com.siaga.model;

public class TempatEvakuasi extends TitikLokasi {
    private String statusKeamanan; // AMAN, WASPADA, TIDAK_AMAN

    public TempatEvakuasi(int id, String nama, String alamat, int kapasitas, int jumlahPenghuni,
                          double latitude, double longitude, String statusKeamanan) {
        super(id, nama, alamat, kapasitas, jumlahPenghuni, latitude, longitude);
        this.statusKeamanan = statusKeamanan;
    }

    @Override
    public String status() {
        return statusKeamanan;
    }

    public String getStatusKeamanan() { return statusKeamanan; }
    public void setStatusKeamanan(String s) { this.statusKeamanan = s; }
}