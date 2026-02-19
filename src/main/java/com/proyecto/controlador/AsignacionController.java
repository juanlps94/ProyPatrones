package com.proyecto.controlador;

import com.proyecto.dao.CasoDAO;
import com.proyecto.modelo.Caso;

import java.util.List;

public class AsignacionController {

    private CasoDAO casoDAO;

    public AsignacionController() {
        casoDAO = new CasoDAO();
    }

    public void asignar(int casoId, int usuarioId) {
        casoDAO.asignarCaso(casoId, usuarioId);
    }

    public List<Caso> obtenerCasos() {
        return casoDAO.listarCasos();
    }
}
