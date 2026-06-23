package com.tfg.dao;

import com.tfg.connection.DBConnection;
import com.tfg.model.Ingreso;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class IngresoDao {

    public void save(Ingreso ingreso) throws SQLException {
        String sql = """
                INSERT INTO ingreso (concepto, importe, fecha, categoria_id)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, ingreso.getConcepto());
            statement.setBigDecimal(2, ingreso.getImporte());
            statement.setDate(3, Date.valueOf(ingreso.getFecha()));
            statement.setInt(4, ingreso.getCategoriaId());
            statement.executeUpdate();
        }
    }

    public List<Ingreso> findAll() throws SQLException {
        String sql = """
                SELECT i.id, i.concepto, i.importe, i.fecha, i.categoria_id, c.nombre AS categoria_nombre
                FROM ingreso i
                INNER JOIN categoria c ON c.id = i.categoria_id
                ORDER BY i.fecha DESC, i.id DESC
                """;
        List<Ingreso> ingresos = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                ingresos.add(new Ingreso(
                        resultSet.getInt("id"),
                        resultSet.getString("concepto"),
                        resultSet.getBigDecimal("importe"),
                        resultSet.getDate("fecha").toLocalDate(),
                        resultSet.getInt("categoria_id"),
                        resultSet.getString("categoria_nombre")
                ));
            }
        }

        return ingresos;
    }

    public List<Ingreso> findByCategoria(int categoriaId) throws SQLException {
        String sql = """
                SELECT i.id, i.concepto, i.importe, i.fecha, i.categoria_id, c.nombre AS categoria_nombre
                FROM ingreso i
                INNER JOIN categoria c ON c.id = i.categoria_id
                WHERE i.categoria_id = ?
                ORDER BY i.fecha DESC, i.id DESC
                """;
        List<Ingreso> ingresos = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, categoriaId);

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                ingresos.add(new Ingreso(
                        resultSet.getInt("id"),
                        resultSet.getString("concepto"),
                        resultSet.getBigDecimal("importe"),
                        resultSet.getDate("fecha").toLocalDate(),
                        resultSet.getInt("categoria_id"),
                        resultSet.getString("categoria_nombre")
                ));
            }
        }

        return ingresos;
    }

    public List<Ingreso> findByFiltros(Integer categoriaId, LocalDate fechaDesde, LocalDate fechaHasta) throws SQLException {
        StringBuilder sql = new StringBuilder("""
                SELECT i.id, i.concepto, i.importe, i.fecha, i.categoria_id, c.nombre AS categoria_nombre
                FROM ingreso i
                INNER JOIN categoria c ON c.id = i.categoria_id
                WHERE 1 = 1
                """);

        List<Object> parametros = new ArrayList<>();
        if (categoriaId != null) {
            sql.append(" AND i.categoria_id = ?");
            parametros.add(categoriaId);
        }
        if (fechaDesde != null) {
            sql.append(" AND i.fecha >= ?");
            parametros.add(Date.valueOf(fechaDesde));
        }
        if (fechaHasta != null) {
            sql.append(" AND i.fecha <= ?");
            parametros.add(Date.valueOf(fechaHasta));
        }
        sql.append(" ORDER BY i.fecha DESC, i.id DESC");

        List<Ingreso> ingresos = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql.toString())) {
            for (int i = 0; i < parametros.size(); i++) {
                statement.setObject(i + 1, parametros.get(i));
            }

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                ingresos.add(new Ingreso(
                        resultSet.getInt("id"),
                        resultSet.getString("concepto"),
                        resultSet.getBigDecimal("importe"),
                        resultSet.getDate("fecha").toLocalDate(),
                        resultSet.getInt("categoria_id"),
                        resultSet.getString("categoria_nombre")
                ));
            }
        }

        return ingresos;
    }

    public BigDecimal getTotal() throws SQLException {
        String sql = "SELECT COALESCE(SUM(importe), 0) AS total FROM ingreso";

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
        String sql = "DELETE FROM ingreso WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        }
    }
}
