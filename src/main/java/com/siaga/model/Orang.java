package com.siaga.model;

/** Kelas abstrak dasar untuk semua orang (ABSTRAKSI). */
public abstract class Orang {
    protected int id;
    protected String nama;
    protected String kontak;

    public Orang(int id, String nama, String kontak) {
        this.id = id;
        this.nama = nama;
        this.kontak = kontak;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNama() { return nama; }
    public void setNama(String nama) {
        if (nama == null || nama.isBlank()) throw new IllegalArgumentException("Nama tidak boleh kosong");
        this.nama = nama;
    }
    public String getKontak() { return kontak; }
    public void setKontak(String kontak) { this.kontak = kontak; }
}