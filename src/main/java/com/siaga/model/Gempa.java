package com.siaga.model;

public class Gempa extends Bencana {
    private double magnitudo; // Skala Richter

    public Gempa(int id, String lokasi, String waktu, int keparahan, String status, double magnitudo) {
        super(id, lokasi, waktu, keparahan, status);
        this.jenis = "Gempa Bumi";
        this.magnitudo = magnitudo;
        this.skorRisiko = hitungRisiko();
    }

    @Override
    public double hitungRisiko() {
        return (keparahan * 10) + (magnitudo * 5);
    }

    @Override
    public String panduanEvakuasi() {
        return """
            PANDUAN EVAKUASI GEMPA BUMI
            1. Tetap tenang dan jangan panik.
            2. Lindungi kepala dengan tangan atau benda keras.
            3. Berlindung di bawah meja yang kokoh (Drop, Cover, Hold On).
            4. Jauhi jendela, kaca, dan benda yang mudah jatuh.
            5. Setelah guncangan berhenti, keluar dengan tertib menuju titik kumpul.
            6. Jangan gunakan lift saat evakuasi.
            7. Periksa kondisi sekitar sebelum kembali ke dalam gedung.
            """;
    }

    public double getMagnitudo() { return magnitudo; }
    public void setMagnitudo(double magnitudo) {
        this.magnitudo = magnitudo;
        this.skorRisiko = hitungRisiko();
    }
}