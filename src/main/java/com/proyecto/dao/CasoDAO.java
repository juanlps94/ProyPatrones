package com.proyecto.dao;

import com.proyecto.modelo.CasoInvestigacion;

import java.util.ArrayList;
import java.util.List;

public class CasoDAO {

    private static List<CasoInvestigacion> listaCasos = new ArrayList<>();

    public void guardar(CasoInvestigacion caso) {
        listaCasos.add(caso);
    }

    public List<CasoInvestigacion> obtenerTodos() {
        return listaCasos;
    }

    public List<CasoInvestigacion> obtenerPorInvestigador(String investigador) {
    return listaCasos.stream()
            .filter(c -> c.getInvestigador().equals(investigador))
            .toList();
}

}
