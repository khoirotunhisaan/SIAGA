package com.siaga.model;

public class Posko extends TitikLokasi {
    private String penanggungJawab;

    public Posko(int id, String nama, String alamat, int kapasitas, int jumlahPenghuni,
                 double latitude, double longitude, String penanggungJawab) {
        super(id, nama, alamat, kapasitas, jumlahPenghuni, latitude, longitude);
        this.penanggungJawab = penanggungJawab;
    }

    @Override
    public String status() {
        if (jumlahPenghuni == 0) return "KOSONG";
        if (jumlahPenghuni >= kapasitas) return "PENUH";
        if (jumlahPenghuni >= kapasitas * 0.75) return "HAMPIR PENUH";
        return "TERSEDIA";
    }

    public String getPenanggungJawab() { return penanggungJawab; }
    public void setPenanggungJawab(String p) { this.penanggungJawab = p; }
}