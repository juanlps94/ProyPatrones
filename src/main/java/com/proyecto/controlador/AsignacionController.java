package com.proyecto.controlador;


import com.proyecto.dao.CasoDAO;
import com.proyecto.modelo.CasoInvestigacion;

import java.util.List;

public class AsignacionController {

    private CasoDAO casoDAO;

    public AsignacionController() {
        casoDAO = new CasoDAO();
    }

    public List<CasoInvestigacion> obtenerCasos() {
        return casoDAO.obtenerTodos();
    }

    public void reasignarCaso(CasoInvestigacion caso, String nuevoInvestigador) {
        caso.reasignarInvestigador(nuevoInvestigador);
    }
}
