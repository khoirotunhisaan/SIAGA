
### `CONTRIBUTING.md`

```markdown
# Panduan Kontribusi SIAGA

## Pembagian Tanggung Jawab

### 1. Nabil Al Fijar (250810701100031)
- Struktur awal proyek Maven
- `database/DatabaseConnection.java`
- `database/DatabaseInitializer.java` + seed data
- `repository/BencanaRepository.java`, `repository/PoskoRepository.java`
- `repository/UserRepository.java`
- Pengujian lapisan database

### 2. Auzan Valy Hafidza (250810701100052)
- `model/Bencana.java` (abstract)
- `model/Gempa.java`, `Tsunami.java`, `Banjir.java`, `Longsor.java`
- Override `hitungRisiko()` & `panduanEvakuasi()`
- `model/Orang.java`, `model/Korban.java`
- `service/KorbanService.java`, `repository/KorbanRepository.java`
- `ui/KorbanPanel.java`
- Unit test model bencana

### 3. Khoirotun Hisan Br.B (250810701100065) — Integrator Utama
- `Main.java` dan bootstrapping aplikasi
- Arsitektur layer (controller, service, repository)
- Seluruh `component/` (Sidebar, TopBar, StatCard, StyledButton)
- `ui/LoginFrame.java`, `ui/DashboardFrame.java`, `ui/DashboardPanel.java`
- Navigasi antar-halaman & integrasi modul
- `ui/EvakuasiPanel.java` (polimorfisme panduan)
- Review akhir & merging seluruh kontribusi

### 4. Shandy Aprilliko Hartianto (250810701100094)
- `model/Relawan.java`, `Logistik.java`, `Penugasan.java`
- `repository/RelawanRepository.java`, `LogistikRepository.java`, `PenugasanRepository.java`
- `service/RelawanService.java`, `LogistikService.java`, `PenugasanService.java`
- `ui/RelawanPanel.java`, `ui/LogistikPanel.java`, `ui/PenugasanPanel.java`
- `ui/LaporanPanel.java` + ekspor CSV
- Pengujian fitur manajemen

## Aturan Commit
- Gunakan format Conventional Commits: `feat|fix|docs|test|refactor(scope): message`
- Satu commit = satu tanggung jawab
- Wajib review minimal 1 anggota lain sebelum merge ke `main`

## Alur Git
1. Setiap anggota membuat branch fitur: `feature/<nama>-<modul>`
2. Selesaikan fitur → buka Pull Request
3. Reviewer approve → merge ke `main`