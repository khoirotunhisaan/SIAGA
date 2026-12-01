package com.siaga.model;

/** Kelas abstrak untuk lokasi (ABSTRAKSI). */
public abstract class TitikLokasi {
    protected int id;
    protected String nama;
    protected String alamat;
    protected int kapasitas;
    protected int jumlahPenghuni;
    protected double latitude;
    protected double longitude;

    public TitikLokasi(int id, String nama, String alamat, int kapasitas, int jumlahPenghuni,
                       double latitude, double longitude) {
        this.id = id;
        this.nama = nama;
        this.alamat = alamat;
        setKapasitas(kapasitas);
        setJumlahPenghuni(jumlahPenghuni);
        this.latitude = latitude;
        this.longitude = longitude;
    }

    /** Setiap titik lokasi punya status sendiri. */
    public abstract String status();

    public int getSisaKapasitas() { return kapasitas - jumlahPenghuni; }
    public boolean hasAvailableCapacity() { return getSisaKapasitas() > 0; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public int getKapasitas() { return kapasitas; }

    public void setKapasitas(int kapasitas) {
        if (kapasitas < 0) throw new IllegalArgumentException("Kapasitas tidak boleh negatif");
        this.kapasitas = kapasitas;
    }

    public int getJumlahPenghuni() { return jumlahPenghuni; }

    public void setJumlahPenghuni(int jumlahPenghuni) {
        if (jumlahPenghuni < 0) throw new IllegalArgumentException("Jumlah penghuni tidak boleh negatif");
        if (jumlahPenghuni > kapasitas) throw new IllegalArgumentException("Jumlah penghuni melebihi kapasitas");
        this.jumlahPenghuni = jumlahPenghuni;
    }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    @Override
    public String toString() { return nama + " [" + status() + "]"; }
}