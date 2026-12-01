package com.siaga.database;

import java.io.File;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initialize() {
        File folder = new File("database");
        if (!folder.exists()) folder.mkdirs();

        try (Connection c = DatabaseConnection.getConnection(); Statement s = c.createStatement()) {
            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS users (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    username TEXT UNIQUE NOT NULL,
                    password TEXT NOT NULL,
                    nama_lengkap TEXT NOT NULL,
                    role TEXT NOT NULL DEFAULT 'ADMIN'
                )""");

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS bencana (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    jenis TEXT NOT NULL,
                    lokasi TEXT NOT NULL,
                    waktu TEXT NOT NULL,
                    keparahan INTEGER NOT NULL,
                    parameter REAL DEFAULT 0,
                    skor_risiko REAL NOT NULL,
                    status TEXT NOT NULL DEFAULT 'AKTIF'
                )""");

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS posko (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nama TEXT NOT NULL,
                    alamat TEXT,
                    kapasitas INTEGER NOT NULL,
                    jumlah_penghuni INTEGER NOT NULL DEFAULT 0,
                    latitude REAL DEFAULT 0,
                    longitude REAL DEFAULT 0,
                    penanggung_jawab TEXT
                )""");

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS tempat_evakuasi (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nama TEXT NOT NULL,
                    alamat TEXT,
                    kapasitas INTEGER NOT NULL,
                    jumlah_penghuni INTEGER NOT NULL DEFAULT 0,
                    latitude REAL DEFAULT 0,
                    longitude REAL DEFAULT 0,
                    status_keamanan TEXT NOT NULL DEFAULT 'AMAN'
                )""");

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS logistik (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nama TEXT NOT NULL,
                    kategori TEXT NOT NULL,
                    stok INTEGER NOT NULL DEFAULT 0,
                    batas_minimum INTEGER NOT NULL DEFAULT 0,
                    satuan TEXT NOT NULL
                )""");

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS relawan (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nama TEXT NOT NULL,
                    kontak TEXT,
                    keahlian TEXT NOT NULL,
                    ketersediaan TEXT NOT NULL DEFAULT 'TERSEDIA'
                )""");

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS korban (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nama TEXT NOT NULL,
                    kontak TEXT,
                    lokasi TEXT,
                    kondisi TEXT NOT NULL,
                    kebutuhan TEXT,
                    status_penanganan TEXT NOT NULL DEFAULT 'BELUM'
                )""");

            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS penugasan (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    relawan_id INTEGER NOT NULL,
                    posko_id INTEGER NOT NULL,
                    bencana_id INTEGER,
                    status TEXT NOT NULL DEFAULT 'MENUNGGU',
                    tanggal TEXT NOT NULL,
                    FOREIGN KEY (relawan_id) REFERENCES relawan(id) ON DELETE CASCADE,
                    FOREIGN KEY (posko_id) REFERENCES posko(id) ON DELETE CASCADE,
                    FOREIGN KEY (bencana_id) REFERENCES bencana(id) ON DELETE SET NULL
                )""");

            seedData(c);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void seedData(Connection c) throws SQLException {
        var rs = c.createStatement().executeQuery("SELECT COUNT(*) FROM users");
        if (rs.next() && rs.getInt(1) == 0) {
            c.createStatement().executeUpdate(
                "INSERT INTO users(username,password,nama_lengkap,role) VALUES " +
                "('admin','admin123','Administrator SIAGA','ADMIN')," +
                "('demo','demo123','Pengguna Demo','USER')");
        }

        rs = c.createStatement().executeQuery("SELECT COUNT(*) FROM bencana");
        if (rs.next() && rs.getInt(1) == 0) {
            c.createStatement().executeUpdate(
                "INSERT INTO bencana(jenis,lokasi,waktu,keparahan,parameter,skor_risiko,status) VALUES " +
                "('Gempa Bumi','Banda Aceh','2024-12-20 08:30',4,6.2,71.0,'AKTIF')," +
                "('Banjir','Aceh Besar','2024-12-18 14:00',3,1.5,33.0,'DITANGANI')," +
                "('Tanah Longsor','Pidie','2024-12-15 19:20',2,800,12.4,'SELESAI')");
        }

        rs = c.createStatement().executeQuery("SELECT COUNT(*) FROM posko");
        if (rs.next() && rs.getInt(1) == 0) {
            c.createStatement().executeUpdate(
                "INSERT INTO posko(nama,alamat,kapasitas,jumlah_penghuni,latitude,longitude,penanggung_jawab) VALUES " +
                "('Posko Utama','Banda Aceh',200,150,5.55,95.32,'Budi')," +
                "('Posko Sigli','Pidie',100,80,5.38,95.96,'Sari')," +
                "('Posko Lhokseumawe','Lhokseumawe',120,120,5.18,97.15,'Ahmad')");
        }

        rs = c.createStatement().executeQuery("SELECT COUNT(*) FROM tempat_evakuasi");
        if (rs.next() && rs.getInt(1) == 0) {
            c.createStatement().executeUpdate(
                "INSERT INTO tempat_evakuasi(nama,alamat,kapasitas,jumlah_penghuni,latitude,longitude,status_keamanan) VALUES " +
                "('SDN 1 Banda Aceh','Jl. Sudirman',300,0,5.55,95.34,'AMAN')," +
                "('Masjid Raya','Jl. Teuku Umar',500,0,5.55,95.33,'AMAN')," +
                "('Gedung Serbaguna','Jl. Diponegoro',150,0,5.54,95.31,'WASPADA')");
        }

        rs = c.createStatement().executeQuery("SELECT COUNT(*) FROM logistik");
        if (rs.next() && rs.getInt(1) == 0) {
            c.createStatement().executeUpdate(
                "INSERT INTO logistik(nama,kategori,stok,batas_minimum,satuan) VALUES " +
                "('Beras','Makanan',500,100,'kg')," +
                "('Air Mineral','Minuman',200,50,'dus')," +
                "('Makanan Siap Saji','Makanan',80,100,'box')," +
                "('Obat-obatan','Kesehatan',150,30,'kit')," +
                "('Selimut','Sandang',300,50,'lembar')");
        }

        rs = c.createStatement().executeQuery("SELECT COUNT(*) FROM relawan");
        if (rs.next() && rs.getInt(1) == 0) {
            c.createStatement().executeUpdate(
                "INSERT INTO relawan(nama,kontak,keahlian,ketersediaan) VALUES " +
                "('Ahmad Fauzi','0812-1111','Medis','TERSEDIA')," +
                "('Budi Santoso','0812-2222','SAR','BERTUGAS')," +
                "('Citra Dewi','0812-3333','Dapur Umum','TERSEDIA')," +
                "('Dedi Kurniawan','0812-4444','Logistik','TERSEDIA')," +
                "('Eka Putri','0812-5555','Evakuasi','TIDAK_AKTIF')");
        }

        rs = c.createStatement().executeQuery("SELECT COUNT(*) FROM korban");
        if (rs.next() && rs.getInt(1) == 0) {
            c.createStatement().executeUpdate(
                "INSERT INTO korban(nama,kontak,lokasi,kondisi,kebutuhan,status_penanganan) VALUES " +
                "('Fajar','0813-1111','Banda Aceh','Ringan','Makanan','SELESAI')," +
                "('Gita','0813-2222','Aceh Besar','Sedang','Obat-obatan','PROSES')," +
                "('Hadi','0813-3333','Pidie','Berat','Rujukan RS','BELUM')");
        }

        rs = c.createStatement().executeQuery("SELECT COUNT(*) FROM penugasan");
        if (rs.next() && rs.getInt(1) == 0) {
            c.createStatement().executeUpdate(
                "INSERT INTO penugasan(relawan_id,posko_id,bencana_id,status,tanggal) VALUES " +
                "(2,1,1,'BERTUGAS','2024-12-20')," +
                "(1,2,2,'SELESAI','2024-12-18')");
        }
    }
}