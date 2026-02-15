package com.proyecto.controlador;

import com.proyecto.dao.CasoDAO;
import com.proyecto.modelo.CasoInvestigacion;

import java.util.List;

public class InvestigadorController {

    private CasoDAO dao;

    public InvestigadorController() {
        dao = new CasoDAO();
    }

    public List<CasoInvestigacion> obtenerMisCasos(String investigador) {
        return dao.obtenerPorInvestigador(investigador);
    }
}
