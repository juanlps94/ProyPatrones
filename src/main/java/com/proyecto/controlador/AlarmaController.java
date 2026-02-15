package com.proyecto.controlador;

import com.proyecto.dao.CasoDAO;
import com.proyecto.modelo.CasoInvestigacion;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class AlarmaController {

    private CasoDAO dao;

    public AlarmaController() {
        dao = new CasoDAO();
    }

    public List<CasoInvestigacion> obtenerCasosSinAtencion(int horas) {

        return dao.obtenerTodos().stream()
                .filter(c -> {
                    Duration d = Duration.between(
                            c.getUltimaActualizacion(),
                            LocalDateTime.now()
                    );
                    return d.toHours() >= horas;
                })
                .collect(Collectors.toList());
    }
}
