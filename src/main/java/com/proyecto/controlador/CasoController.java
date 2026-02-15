package com.proyecto.controlador;

import com.proyecto.modelo.CasoFactory;
import com.proyecto.modelo.CasoInvestigacion;

import java.time.LocalDate;

public class CasoController {

    public CasoInvestigacion registrarCaso(
            String tipo,
            String expediente,
            String investigador,
            String tipoIrregularidad,
            String subtipo,
            String descripcion
    ) {

        CasoInvestigacion caso = CasoFactory.crearCaso(tipo);

        caso.setNroExpediente(expediente);
        caso.setInvestigador(investigador);
        caso.setFechaInicio(LocalDate.now());
        caso.setTipoIrregularidad(tipoIrregularidad);
        caso.setSubtipoIrregularidad(subtipo);
        caso.setDescripcion(descripcion);

        // Aquí luego irá el DAO.save()

        return caso;
    }
}
