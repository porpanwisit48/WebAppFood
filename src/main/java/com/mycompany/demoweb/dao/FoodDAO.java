package com.mycompany.demoweb.dao;

import com.mycompany.demoweb.model.Food;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoodDAO {

    // ✅ โหลด MySQL JDBC Driver ชัวร์ ๆ
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL Driver not found", e);
        }
    }

    // ✅ ปรับรหัสผ่านตามเครื่องคุณ
    private static final String USER = "root";
    private static final String PASS = "admin1234";

    // ✅ URL พร้อมพารามิเตอร์แก้ public key + ปิด SSL
    private static final String URL =
            "jdbc:mysql://localhost:3306/demoweb"
          + "?useUnicode=true&characterEncoding=UTF-8"
          + "&allowPublicKeyRetrieval=true"
          + "&useSSL=false"
          + "&serverTimezone=UTC";

    private Connection getConn() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // --------- CRUD ---------

    public List<Food> listAll() throws SQLException {
        String sql = "SELECT id, name, price, note FROM food ORDER BY id DESC";
        List<Food> list = new ArrayList<>();
        try (Connection c = getConn();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Food f = new Food();
                f.setId(rs.getInt("id"));
                f.setName(rs.getString("name"));
                f.setPrice(rs.getBigDecimal("price"));
                f.setNote(rs.getString("note"));
                list.add(f);
            }
        }
        return list;
    }

    public Food findById(int id) throws SQLException {
        String sql = "SELECT id, name, price, note FROM food WHERE id = ?";
        try (Connection c = getConn();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Food f = new Food();
                    f.setId(rs.getInt("id"));
                    f.setName(rs.getString("name"));
                    f.setPrice(rs.getBigDecimal("price"));
                    f.setNote(rs.getString("note"));
                    return f;
                }
            }
        }
        return null;
    }

    public int insert(Food f) throws SQLException {
        String sql = "INSERT INTO food(name, price, note) VALUES(?, ?, ?)";
        try (Connection c = getConn();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, f.getName());
            ps.setBigDecimal(2, safeBD(f.getPrice()));
            ps.setString(3, f.getNote());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        }
        return 0;
    }

    public int update(Food f) throws SQLException {
        String sql = "UPDATE food SET name = ?, price = ?, note = ? WHERE id = ?";
        try (Connection c = getConn();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, f.getName());
            ps.setBigDecimal(2, safeBD(f.getPrice()));
            ps.setString(3, f.getNote());
            ps.setInt(4, f.getId());
            return ps.executeUpdate();
        }
    }

    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM food WHERE id = ?";
        try (Connection c = getConn();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    // helper
    private static BigDecimal safeBD(BigDecimal bd) {
        return bd == null ? BigDecimal.ZERO : bd;
    }
}
