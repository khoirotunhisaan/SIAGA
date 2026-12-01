package com.siaga.repository;

import com.siaga.database.DatabaseConnection;
import com.siaga.model.Logistik;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LogistikRepository {

    public List<Logistik> findAll() {
        List<Logistik> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM logistik ORDER BY id DESC")) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public Logistik findById(int id) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM logistik WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public int insert(Logistik l) {
        String sql = "INSERT INTO logistik(nama,kategori,stok,batas_minimum,satuan) VALUES (?,?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, l.getNama());
            ps.setString(2, l.getKategori());
            ps.setInt(3, l.getStok());
            ps.setInt(4, l.getBatasMinimum());
            ps.setString(5, l.getSatuan());
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) { if (k.next()) return k.getInt(1); }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    public void update(Logistik l) {
        String sql = "UPDATE logistik SET nama=?,kategori=?,stok=?,batas_minimum=?,satuan=? WHERE id=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, l.getNama());
            ps.setString(2, l.getKategori());
            ps.setInt(3, l.getStok());
            ps.setInt(4, l.getBatasMinimum());
            ps.setString(5, l.getSatuan());
            ps.setInt(6, l.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void delete(int id) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM logistik WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public int totalStok() {
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT COALESCE(SUM(stok),0) FROM logistik")) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0;
    }

    public List<Logistik> findMenipis() {
        List<Logistik> list = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT * FROM logistik WHERE stok <= batas_minimum")) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    private Logistik map(ResultSet rs) throws SQLException {
        return new Logistik(rs.getInt("id"), rs.getString("nama"), rs.getString("kategori"),
                rs.getInt("stok"), rs.getInt("batas_minimum"), rs.getString("satuan"));
    }
}