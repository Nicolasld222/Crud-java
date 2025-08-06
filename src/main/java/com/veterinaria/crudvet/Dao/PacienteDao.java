package com.veterinaria.crudvet.Dao;


import com.veterinaria.crudvet.Modelo.Paciente;
import com.veterinaria.crudvet.bd.ConnectionPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PacienteDao {
    public void crear(Paciente p) throws SQLException {
        String sql = "INSERT INTO pacientes (tipo_animal, nombre_dueno) VALUES (?, ?)";
        try (Connection conn = ConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.tipoAnimal());
            ps.setString(2, p.nombreDueno());
            ps.executeUpdate();
        }
    }

    public Optional<Paciente> buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, tipo_animal, nombre_dueno FROM pacientes WHERE id = ?";
        try (Connection conn = ConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Paciente(
                            rs.getInt("id"),
                            rs.getString("tipo_animal"),
                            rs.getString("nombre_dueno")
                    ));
                }
            }
        }
        return Optional.empty();
    }

    public List<Paciente> listarTodos() throws SQLException {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT id, tipo_animal, nombre_dueno FROM pacientes";
        try (Connection conn = ConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Paciente(
                        rs.getInt("id"),
                        rs.getString("tipo_animal"),
                        rs.getString("nombre_dueno")
                ));
            }
        }
        return lista;
    }

    public void actualizar(Paciente p) throws SQLException {
        String sql = "UPDATE pacientes SET tipo_animal = ?, nombre_dueno = ? WHERE id = ?";
        try (Connection conn = ConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.tipoAnimal());
            ps.setString(2, p.nombreDueno());
            ps.setInt(3, p.id());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM pacientes WHERE id = ?";
        try (Connection conn = ConnectionPool.getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
