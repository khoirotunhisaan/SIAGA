package com.siaga.repository;

import com.siaga.database.DatabaseConnection;
import com.siaga.model.Relawan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RelawanRepository {

    public List<Relawan> findAll() {
        List<Relawan> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM relawan ORDER BY id DESC")) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public Relawan findById(int id) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM relawan WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return map(rs); }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public int insert(Relawan r) {
        String sql = "INSERT INTO relawan(nama,kontak,keahlian,ketersediaan) VALUES (?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, r.getNama());
            ps.setString(2, r.getKontak());
            ps.setString(3, r.getKeahlian());
            ps.setString(4, r.getKetersediaan());
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) { if (k.next()) return k.getInt(1); }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    public void update(Relawan r) {
        String sql = "UPDATE relawan SET nama=?,kontak=?,keahlian=?,ketersediaan=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, r.getNama());
            ps.setString(2, r.getKontak());
            ps.setString(3, r.getKeahlian());
            ps.setString(4, r.getKetersediaan());
            ps.setInt(5, r.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void delete(int id) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM relawan WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public int countAll() {
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT COUNT(*) FROM relawan")) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    private Relawan map(ResultSet rs) throws SQLException {
        return new Relawan(rs.getInt("id"), rs.getString("nama"), rs.getString("kontak"),
                rs.getString("keahlian"), rs.getString("ketersediaan"));
    }
}