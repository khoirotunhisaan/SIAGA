package com.siaga.model;

/** Kelas abstrak dasar untuk semua jenis bencana (ABSTRAKSI + POLIMORFISME). */
public abstract class Bencana {
    protected int id;
    protected String jenis;
    protected String lokasi;
    protected String waktu;
    protected int keparahan; // 1..5
    protected double skorRisiko;
    protected String status; // AKTIF, DITANGANI, SELESAI

    public Bencana(int id, String lokasi, String waktu, int keparahan, String status) {
        this.id = id;
        this.lokasi = lokasi;
        this.waktu = waktu;
        setKeparahan(keparahan);
        this.status = status;
        this.skorRisiko = hitungRisiko();
    }

    /** Setiap jenis bencana WAJIB mengoverride method ini. */
    public abstract double hitungRisiko();

    /** Setiap jenis bencana memiliki panduan berbeda. */
    public abstract String panduanEvakuasi();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getJenis() { return jenis; }
    public void setJenis(String jenis) { this.jenis = jenis; }
    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }
    public String getWaktu() { return waktu; }
    public void setWaktu(String waktu) { this.waktu = waktu; }

    public int getKeparahan() { return keparahan; }

    public void setKeparahan(int keparahan) {
        if (keparahan < 1 || keparahan > 5) {
            throw new IllegalArgumentException("Tingkat keparahan harus 1-5");
        }
        this.keparahan = keparahan;
        this.skorRisiko = hitungRisiko();
    }

    public double getSkorRisiko() { return skorRisiko; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return jenis + " di " + lokasi + " (skor: " + String.format("%.2f", skorRisiko) + ")";
    }
}