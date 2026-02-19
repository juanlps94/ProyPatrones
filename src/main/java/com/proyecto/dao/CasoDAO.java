package com.proyecto.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Collection;
import java.util.List;

import com.proyecto.modelo.Caso;
import com.proyecto.modelo.CasoInvestigacion;

public class CasoDAO {

    public void guardarCaso(Caso caso) {

    String sql = "INSERT INTO caso(titulo, descripcion, estado, fecha_creacion, tipo) "
               + "VALUES (?, ?, ?, ?, ?)";;

    try (Connection conn = ConexionBD.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, caso.getTitulo());
        ps.setString(2, caso.getDescripcion());
        ps.setString(3, caso.getEstado());
        ps.setString(4, caso.getFechaCreacion());
        ps.setString(5, caso.getTipo());

        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
    }

    public List<Caso> listarCasos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listarCasos'");
    }

    public void asignarCaso(int casoId, int usuarioId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'asignarCaso'");
    }

    public Collection<CasoInvestigacion> obtenerTodos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'obtenerTodos'");
    }
}
