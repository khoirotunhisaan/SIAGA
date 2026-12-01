package com.siaga.repository;

import com.siaga.database.DatabaseConnection;
import com.siaga.model.Korban;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KorbanRepository {

    public List<Korban> findAll() {
        List<Korban> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM korban ORDER BY id DESC")) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public int insert(Korban k) {
        String sql = "INSERT INTO korban(nama,kontak,lokasi,kondisi,kebutuhan,status_penanganan) VALUES (?,?,?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, k.getNama());
            ps.setString(2, k.getKontak());
            ps.setString(3, k.getLokasi());
            ps.setString(4, k.getKondisi());
            ps.setString(5, k.getKebutuhan());
            ps.setString(6, k.getStatusPenanganan());
            ps.executeUpdate();
            try (ResultSet key = ps.getGeneratedKeys()) { if (key.next()) return key.getInt(1); }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    public void update(Korban k) {
        String sql = "UPDATE korban SET nama=?,kontak=?,lokasi=?,kondisi=?,kebutuhan=?,status_penanganan=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, k.getNama());
            ps.setString(2, k.getKontak());
            ps.setString(3, k.getLokasi());
            ps.setString(4, k.getKondisi());
            ps.setString(5, k.getKebutuhan());
            ps.setString(6, k.getStatusPenanganan());
            ps.setInt(7, k.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void delete(int id) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM korban WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public int countAll() {
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT COUNT(*) FROM korban")) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    private Korban map(ResultSet rs) throws SQLException {
        return new Korban(rs.getInt("id"), rs.getString("nama"), rs.getString("kontak"),
                rs.getString("lokasi"), rs.getString("kondisi"),
                rs.getString("kebutuhan"), rs.getString("status_penanganan"));
    }
}