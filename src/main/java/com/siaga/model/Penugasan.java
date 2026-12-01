package com.siaga.model;

public class Penugasan {
    private int id;
    private int relawanId;
    private String relawanNama;
    private int poskoId;
    private String poskoNama;
    private Integer bencanaId;
    private String bencanaJenis;
    private String status; // MENUNGGU, BERTUGAS, SELESAI
    private String tanggal;

    public Penugasan(int id, int relawanId, String relawanNama, int poskoId, String poskoNama,
                     Integer bencanaId, String bencanaJenis, String status, String tanggal) {
        this.id = id;
        this.relawanId = relawanId;
        this.relawanNama = relawanNama;
        this.poskoId = poskoId;
        this.poskoNama = poskoNama;
        this.bencanaId = bencanaId;
        this.bencanaJenis = bencanaJenis;
        this.status = status;
        this.tanggal = tanggal;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getRelawanId() { return relawanId; }
    public void setRelawanId(int relawanId) { this.relawanId = relawanId; }
    public String getRelawanNama() { return relawanNama; }
    public void setRelawanNama(String n) { this.relawanNama = n; }
    public int getPoskoId() { return poskoId; }
    public void setPoskoId(int poskoId) { this.poskoId = poskoId; }
    public String getPoskoNama() { return poskoNama; }
    public void setPoskoNama(String n) { this.poskoNama = n; }
    public Integer getBencanaId() { return bencanaId; }
    public void setBencanaId(Integer bencanaId) { this.bencanaId = bencanaId; }
    public String getBencanaJenis() { return bencanaJenis; }
    public void setBencanaJenis(String b) { this.bencanaJenis = b; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }

    @Override
    public String toString() { return relawanNama + " -> " + poskoNama + " [" + status + "]"; }
}