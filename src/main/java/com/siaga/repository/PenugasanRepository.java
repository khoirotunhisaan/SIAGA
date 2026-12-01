package com.siaga.repository;

import com.siaga.database.DatabaseConnection;
import com.siaga.model.Penugasan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PenugasanRepository {

    public List<Penugasan> findAll() {
        List<Penugasan> list = new ArrayList<>();
        String sql = """
            SELECT p.*, r.nama AS relawan_nama, pk.nama AS posko_nama, b.jenis AS bencana_jenis
            FROM penugasan p
            JOIN relawan r ON p.relawan_id = r.id
            JOIN posko pk ON p.posko_id = pk.id
            LEFT JOIN bencana b ON p.bencana_id = b.id
            ORDER BY p.id DESC
            """;
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public int insert(Penugasan p) {
        String sql = "INSERT INTO penugasan(relawan_id,posko_id,bencana_id,status,tanggal) VALUES (?,?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getRelawanId());
            ps.setInt(2, p.getPoskoId());
            if (p.getBencanaId() != null) ps.setInt(3, p.getBencanaId());
            else ps.setNull(3, Types.INTEGER);
            ps.setString(4, p.getStatus());
            ps.setString(5, p.getTanggal());
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) { if (k.next()) return k.getInt(1); }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    public void updateStatus(int id, String status) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("UPDATE penugasan SET status=? WHERE id=?")) {
            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void delete(int id) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM penugasan WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    /** Relawan yang masih punya penugasan aktif. */
    public boolean hasActiveAssignment(int relawanId) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(
                 "SELECT COUNT(*) FROM penugasan WHERE relawan_id=? AND status IN ('MENUNGGU','BERTUGAS')")) {
            ps.setInt(1, relawanId);
            try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return rs.getInt(1) > 0; }
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public int countAll() {
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT COUNT(*) FROM penugasan")) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    private Penugasan map(ResultSet rs) throws SQLException {
        int bencanaId = rs.getInt("bencana_id");
        Integer bid = rs.wasNull() ? null : bencanaId;
        return new Penugasan(rs.getInt("id"), rs.getInt("relawan_id"), rs.getString("relawan_nama"),
                rs.getInt("posko_id"), rs.getString("posko_nama"),
                bid, rs.getString("bencana_jenis"),
                rs.getString("status"), rs.getString("tanggal"));
    }
}