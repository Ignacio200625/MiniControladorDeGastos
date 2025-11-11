package com.ejemplo.gastos.dao;

import com.ejemplo.gastos.model.Categoria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Categoria {

    @Override
    public List<Categoria> findAll() throws Exception {
        String sql = "SELECT ID, NOMBRE FROM CATEGORIA ORDER BY NOMBRE";
        List<Categoria> out = new ArrayList<>();
        try (Connection con = DataSourceConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                out.add(new Categoria(rs.getInt("ID"), rs.getString("NOMBRE")));
            }
        }
        return out;
    }

    @Override
    public Categoria findById(int id) throws Exception {
        String sql = "SELECT ID, NOMBRE FROM CATEGORIA WHERE ID = ?";
        try (Connection con = DataSourceConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Categoria(rs.getInt("ID"), rs.getString("NOMBRE"));
                }
            }
        }
        return null;
    }
}
