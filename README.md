# SIAGA — Sistem Informasi Aksi dan Gerak Cepat Bencana

Aplikasi desktop Java untuk koordinasi tanggap bencana: pengelolaan posko, logistik, relawan, korban, dan penugasan. Dibuat untuk mata kuliah **Pemrograman Berorientasi Objek (PBO)** Informatika Universitas Syiah Kuala.

## Fitur Utama
- Login & manajemen pengguna
- Dashboard statistik real-time
- Manajemen kejadian bencana (Gempa, Tsunami, Banjir, Longsor) dengan perhitungan risiko
- Panduan evakuasi per jenis bencana (polimorfisme)
- Manajemen posko & tempat evakuasi
- Manajemen logistik dengan batas minimum
- Manajemen relawan & keahlian
- Manajemen penugasan (dengan validasi bentrok)
- Manajemen korban & kebutuhan
- Laporan + ekspor CSV

## Teknologi
- Java 17
- Swing (GUI)
- SQLite + sqlite-jdbc
- Maven
- JUnit 5

## Persyaratan
- JDK 17+
- Maven 3.8+

## Instalasi & Menjalankan
```bash
mvn clean package
mvn exec:java
# atau
java -jar target/siaga-app-1.0.0.jar