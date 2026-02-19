package com.proyecto.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;

public class HistorialAsignacionDAO {

    public void registrarAsignacion(int casoId, int usuarioId) {

        String sql = "INSERT INTO historial_asignacion(caso_id, usuario_id, fecha_asignacion) " +
                     "VALUES (?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, casoId);
            ps.setInt(2, usuarioId);
            ps.setString(3, LocalDateTime.now().toString());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
