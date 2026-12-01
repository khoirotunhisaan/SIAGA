package com.siaga.model;

public class Logistik {
    private int id;
    private String nama;
    private String kategori;
    private int stok;
    private int batasMinimum;
    private String satuan;

    public Logistik(int id, String nama, String kategori, int stok, int batasMinimum, String satuan) {
        this.id = id;
        this.nama = nama;
        this.kategori = kategori;
        setStok(stok);
        setBatasMinimum(batasMinimum);
        this.satuan = satuan;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    public int getStok() { return stok; }

    /** Enkapsulasi: validasi stok tidak boleh negatif. */
    public void setStok(int stok) {
        if (stok < 0) throw new IllegalArgumentException("Stok tidak boleh negatif");
        this.stok = stok;
    }

    public void tambahStok(int jumlah) {
        if (jumlah <= 0) throw new IllegalArgumentException("Jumlah tambah harus > 0");
        setStok(this.stok + jumlah);
    }

    public void kurangiStok(int jumlah) {
        if (jumlah <= 0) throw new IllegalArgumentException("Jumlah kurang harus > 0");
        if (jumlah > this.stok) throw new IllegalArgumentException("Stok tidak mencukupi");
        setStok(this.stok - jumlah);
    }

    public int getBatasMinimum() { return batasMinimum; }
    public void setBatasMinimum(int batasMinimum) {
        if (batasMinimum < 0) throw new IllegalArgumentException("Batas minimum tidak boleh negatif");
        this.batasMinimum = batasMinimum;
    }

    public String getSatuan() { return satuan; }
    public void setSatuan(String satuan) { this.satuan = satuan; }

    public boolean isMenipis() { return stok <= batasMinimum; }

    @Override
    public String toString() { return nama + " (" + stok + " " + satuan + ")"; }
}