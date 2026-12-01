package com.siaga.model;

public class Longsor extends Bencana {
    private double volumeMaterial; // m3

    public Longsor(int id, String lokasi, String waktu, int keparahan, String status, double volumeMaterial) {
        super(id, lokasi, waktu, keparahan, status);
        this.jenis = "Tanah Longsor";
        this.volumeMaterial = volumeMaterial;
        this.skorRisiko = hitungRisiko();
    }

    @Override
    public double hitungRisiko() {
        return (keparahan * 9) + (volumeMaterial / 1000.0 * 3);
    }

    @Override
    public String panduanEvakuasi() {
        return """
            PANDUAN EVAKUASI TANAH LONGSOR
            1. Waspadai suara gemuruh dari lereng atau retakan tanah.
            2. Segera menjauh dari lereng dan area longsor.
            3. Evakuasi ke arah samping, bukan ke arah turunnya material.
            4. Jangan kembali ke area longsor sebelum dinyatakan aman.
            5. Hindari lembah dan alur sungai di bawah lereng.
            6. Laporkan tanda-tanda longsor susulan kepada petugas.
            7. Ikuti jalur evakuasi yang ditetapkan otoritas setempat.
            """;
    }

    public double getVolumeMaterial() { return volumeMaterial; }
    public void setVolumeMaterial(double v) {
        this.volumeMaterial = v;
        this.skorRisiko = hitungRisiko();
    }
}