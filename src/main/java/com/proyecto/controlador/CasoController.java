package com.proyecto.controlador;

import com.proyecto.dao.CasoDAO;
import com.proyecto.modelo.Caso;
import com.proyecto.modelo.CasoFactory;
import com.proyecto.modelo.CasoInvestigacion;

import java.util.List;

public class CasoController {

    private CasoDAO casoDAO;

    public CasoController() {
        casoDAO = new CasoDAO();
    }

    // Crear caso usando Factory
    public void crearCaso(String tipo, String titulo, String descripcion) {

        Caso caso = CasoFactory.crearCaso(tipo, titulo, descripcion);

        casoDAO.guardarCaso(caso);
    }

    public List<Caso> obtenerCasos() {
        return casoDAO.listarCasos();
    }

    public List<Caso> obtenerCasosSinAsignar() {
        return casoDAO.listarCasos();
    }

    public CasoInvestigacion registrarCaso(String selectedItem, String text, String selectedItem2, String text2,
            String text3, String text4) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'registrarCaso'");
    }
}
