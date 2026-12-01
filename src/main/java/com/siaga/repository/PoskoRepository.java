package com.siaga.repository;

import com.siaga.database.DatabaseConnection;
import com.siaga.model.Posko;
import com.siaga.model.TempatEvakuasi;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PoskoRepository {

    // ---- POSKO ----
    public List<Posko> findAllPosko() {
        List<Posko> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM posko ORDER BY id DESC")) {
            while (rs.next()) list.add(mapPosko(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public int insertPosko(Posko p) {
        String sql = "INSERT INTO posko(nama,alamat,kapasitas,jumlah_penghuni,latitude,longitude,penanggung_jawab) VALUES (?,?,?,?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            bindPosko(ps, p);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) { if (k.next()) return k.getInt(1); }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    public void updatePosko(Posko p) {
        String sql = "UPDATE posko SET nama=?,alamat=?,kapasitas=?,jumlah_penghuni=?,latitude=?,longitude=?,penanggung_jawab=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            bindPosko(ps, p);
            ps.setInt(8, p.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deletePosko(int id) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM posko WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private void bindPosko(PreparedStatement ps, Posko p) throws SQLException {
        ps.setString(1, p.getNama());
        ps.setString(2, p.getAlamat());
        ps.setInt(3, p.getKapasitas());
        ps.setInt(4, p.getJumlahPenghuni());
        ps.setDouble(5, p.getLatitude());
        ps.setDouble(6, p.getLongitude());
        ps.setString(7, p.getPenanggungJawab());
    }

    private Posko mapPosko(ResultSet rs) throws SQLException {
        return new Posko(rs.getInt("id"), rs.getString("nama"), rs.getString("alamat"),
                rs.getInt("kapasitas"), rs.getInt("jumlah_penghuni"),
                rs.getDouble("latitude"), rs.getDouble("longitude"),
                rs.getString("penanggung_jawab"));
    }

    // ---- TEMPAT EVAKUASI ----
    public List<TempatEvakuasi> findAllEvakuasi() {
        List<TempatEvakuasi> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM tempat_evakuasi ORDER BY id DESC")) {
            while (rs.next()) list.add(mapEvakuasi(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public int insertEvakuasi(TempatEvakuasi t) {
        String sql = "INSERT INTO tempat_evakuasi(nama,alamat,kapasitas,jumlah_penghuni,latitude,longitude,status_keamanan) VALUES (?,?,?,?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            bindEvakuasi(ps, t);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) { if (k.next()) return k.getInt(1); }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    public void updateEvakuasi(TempatEvakuasi t) {
        String sql = "UPDATE tempat_evakuasi SET nama=?,alamat=?,kapasitas=?,jumlah_penghuni=?,latitude=?,longitude=?,status_keamanan=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            bindEvakuasi(ps, t);
            ps.setInt(8, t.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deleteEvakuasi(int id) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM tempat_evakuasi WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private void bindEvakuasi(PreparedStatement ps, TempatEvakuasi t) throws SQLException {
        ps.setString(1, t.getNama());
        ps.setString(2, t.getAlamat());
        ps.setInt(3, t.getKapasitas());
        ps.setInt(4, t.getJumlahPenghuni());
        ps.setDouble(5, t.getLatitude());
        ps.setDouble(6, t.getLongitude());
        ps.setString(7, t.getStatusKeamanan());
    }

    private TempatEvakuasi mapEvakuasi(ResultSet rs) throws SQLException {
        return new TempatEvakuasi(rs.getInt("id"), rs.getString("nama"), rs.getString("alamat"),
                rs.getInt("kapasitas"), rs.getInt("jumlah_penghuni"),
                rs.getDouble("latitude"), rs.getDouble("longitude"),
                rs.getString("status_keamanan"));
    }

    public int countPosko() {
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT COUNT(*) FROM posko")) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    public int sumPenghuni() {
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT COALESCE(SUM(jumlah_penghuni),0) FROM posko")) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }
}