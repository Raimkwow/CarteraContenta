package com.tfg.dao;

import com.tfg.connection.DBConnection;
import com.tfg.model.Gasto;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class GastoDao {

    public void save(Gasto gasto) throws SQLException {
        String sql = """
                INSERT INTO gasto (concepto, importe, fecha, categoria_id)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, gasto.getConcepto());
            statement.setBigDecimal(2, gasto.getImporte());
            statement.setDate(3, Date.valueOf(gasto.getFecha()));
            statement.setInt(4, gasto.getCategoriaId());
            statement.executeUpdate();
        }
    }

    public List<Gasto> findAll() throws SQLException {
        String sql = """
                SELECT g.id, g.concepto, g.importe, g.fecha, g.categoria_id, c.nombre AS categoria_nombre
                FROM gasto g
                INNER JOIN categoria c ON c.id = g.categoria_id
                ORDER BY g.fecha DESC, g.id DESC
                """;
        List<Gasto> gastos = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                gastos.add(new Gasto(
                        resultSet.getInt("id"),
                        resultSet.getString("concepto"),
                        resultSet.getBigDecimal("importe"),
                        resultSet.getDate("fecha").toLocalDate(),
                        resultSet.getInt("categoria_id"),
                        resultSet.getString("categoria_nombre")
                ));
            }
        }

        return gastos;
    }

    public List<Gasto> findByCategoria(int categoriaId) throws SQLException {
        String sql = """
                SELECT g.id, g.concepto, g.importe, g.fecha, g.categoria_id, c.nombre AS categoria_nombre
                FROM gasto g
                INNER JOIN categoria c ON c.id = g.categoria_id
                WHERE g.categoria_id = ?
                ORDER BY g.fecha DESC, g.id DESC
                """;
        List<Gasto> gastos = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, categoriaId);

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                gastos.add(new Gasto(
                        resultSet.getInt("id"),
                        resultSet.getString("concepto"),
                        resultSet.getBigDecimal("importe"),
                        resultSet.getDate("fecha").toLocalDate(),
                        resultSet.getInt("categoria_id"),
                        resultSet.getString("categoria_nombre")
                ));
            }
        }

        return gastos;
    }

    public List<Gasto> findByFiltros(Integer categoriaId, LocalDate fechaDesde, LocalDate fechaHasta) throws SQLException {
        StringBuilder sql = new StringBuilder("""
                SELECT g.id, g.concepto, g.importe, g.fecha, g.categoria_id, c.nombre AS categoria_nombre
                FROM gasto g
                INNER JOIN categoria c ON c.id = g.categoria_id
                WHERE 1 = 1
                """);

        List<Object> parametros = new ArrayList<>();
        if (categoriaId != null) {
            sql.append(" AND g.categoria_id = ?");
            parametros.add(categoriaId);
        }
        if (fechaDesde != null) {
            sql.append(" AND g.fecha >= ?");
            parametros.add(Date.valueOf(fechaDesde));
        }
        if (fechaHasta != null) {
            sql.append(" AND g.fecha <= ?");
            parametros.add(Date.valueOf(fechaHasta));
        }
        sql.append(" ORDER BY g.fecha DESC, g.id DESC");

        List<Gasto> gastos = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql.toString())) {
            for (int i = 0; i < parametros.size(); i++) {
                statement.setObject(i + 1, parametros.get(i));
            }

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                gastos.add(new Gasto(
                        resultSet.getInt("id"),
                        resultSet.getString("concepto"),
                        resultSet.getBigDecimal("importe"),
                        resultSet.getDate("fecha").toLocalDate(),
                        resultSet.getInt("categoria_id"),
                        resultSet.getString("categoria_nombre")
                ));
            }
        }

        return gastos;
    }

    public BigDecimal getTotal() throws SQLException {
        String sql = "SELECT COALESCE(SUM(importe), 0) AS total FROM gasto";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            if (resultSet.next()) {
                return resultSet.getBigDecimal("total");
            }
        }

        return BigDecimal.ZERO;
    }

    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM gasto WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
