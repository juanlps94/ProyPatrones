package com.proyecto.controlador;


import com.proyecto.dao.MantenimientoDAO;
import com.proyecto.modelo.EntidadGenerica;

import java.util.List;

public class MantenimientoController {

    private MantenimientoDAO dao;

    public MantenimientoController() {
        dao = new MantenimientoDAO();
    }

    public List<EntidadGenerica> obtener(String tipo) {
        return dao.obtener(tipo);
    }

    public void agregar(String tipo, String nombre) {
        dao.guardar(tipo, new EntidadGenerica(nombre));
    }

    public void eliminar(String tipo, EntidadGenerica entidad) {
        dao.eliminar(tipo, entidad);
    }
}
