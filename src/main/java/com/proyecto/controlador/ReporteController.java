package com.proyecto.controlador;


import com.proyecto.dao.CasoDAO;
import com.proyecto.modelo.CasoInvestigacion;

import java.util.*;
import java.util.stream.Collectors;

public class ReporteController {

    private CasoDAO casoDAO;

    public ReporteController() {
        casoDAO = new CasoDAO();
    }

    public Map<String, Long> empresasConMasCasos() {

        return casoDAO.obtenerTodos()
                .stream()
                .collect(Collectors.groupingBy(
                        CasoInvestigacion::getEmpresa,
                        Collectors.counting()
                ));
    }

    public Map<String, Long> investigadoresConMasCasos() {

        return casoDAO.obtenerTodos()
                .stream()
                .collect(Collectors.groupingBy(
                        CasoInvestigacion::getInvestigador,
                        Collectors.counting()
                ));
    }

    public List<CasoInvestigacion> casosConMasDe3Relacionados() {

        return casoDAO.obtenerTodos()
                .stream()
                .filter(c -> c.getCantidadRelacionados() > 3)
                .collect(Collectors.toList());
    }
}
