package com.siaga.repository;

import com.siaga.database.DatabaseConnection;
import com.siaga.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BencanaRepository {

    public List<Bencana> findAll() {
        List<Bencana> list = new ArrayList<>();
        String sql = "SELECT * FROM bencana ORDER BY id DESC";
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public Bencana findById(int id) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM bencana WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public int insert(Bencana b) {
        String sql = "INSERT INTO bencana(jenis,lokasi,waktu,keparahan,parameter,skor_risiko,status) VALUES (?,?,?,?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, b.getJenis());
            ps.setString(2, b.getLokasi());
            ps.setString(3, b.getWaktu());
            ps.setInt(4, b.getKeparahan());
            ps.setDouble(5, parameterDari(b));
            ps.setDouble(6, b.getSkorRisiko());
            ps.setString(7, b.getStatus());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    public void update(Bencana b) {
        String sql = "UPDATE bencana SET jenis=?,lokasi=?,waktu=?,keparahan=?,parameter=?,skor_risiko=?,status=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, b.getJenis());
            ps.setString(2, b.getLokasi());
            ps.setString(3, b.getWaktu());
            ps.setInt(4, b.getKeparahan());
            ps.setDouble(5, parameterDari(b));
            ps.setDouble(6, b.getSkorRisiko());
            ps.setString(7, b.getStatus());
            ps.setInt(8, b.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void delete(int id) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM bencana WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public int countAktif() {
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT COUNT(*) FROM bencana WHERE status='AKTIF'")) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    private double parameterDari(Bencana b) {
        if (b instanceof Gempa g) return g.getMagnitudo();
        if (b instanceof Tsunami t) return t.getKetinggianGelombang();
        if (b instanceof Banjir j) return j.getKetinggianAir();
        if (b instanceof Longsor l) return l.getVolumeMaterial();
        return 0;
    }

    private Bencana map(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String jenis = rs.getString("jenis");
        String lokasi = rs.getString("lokasi");
        String waktu = rs.getString("waktu");
        int keparahan = rs.getInt("keparahan");
        double parameter = rs.getDouble("parameter");
        String status = rs.getString("status");

        switch (jenis) {
            case "Gempa Bumi": return new Gempa(id, lokasi, waktu, keparahan, status, parameter);
            case "Tsunami":    return new Tsunami(id, lokasi, waktu, keparahan, status, parameter);
            case "Banjir":     return new Banjir(id, lokasi, waktu, keparahan, status, parameter);
            case "Tanah Longsor": return new Longsor(id, lokasi, waktu, keparahan, status, parameter);
            default: throw new SQLException("Jenis bencana tidak dikenal: " + jenis);
        }
    }
}