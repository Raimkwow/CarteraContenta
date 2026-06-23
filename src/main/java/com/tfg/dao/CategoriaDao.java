package com.tfg.dao;

import com.tfg.connection.DBConnection;
import com.tfg.model.Categoria;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDao {

    public List<Categoria> findAll() throws SQLException {
        String sql = "SELECT id, nombre FROM categoria ORDER BY nombre";
        return findBySql(sql, null);
    }

    public List<Categoria> findByTipo(String tipo) throws SQLException {
        String sql = "SELECT id, nombre FROM categoria WHERE tipo = ? ORDER BY nombre";
        return findBySql(sql, tipo);
    }

    private List<Categoria> findBySql(String sql, String tipo) throws SQLException {
        List<Categoria> categorias = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            if (tipo != null) {
                statement.setString(1, tipo);
            }

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                categorias.add(new Categoria(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre")
                ));
            }
        }

        return categorias;
    }
}
