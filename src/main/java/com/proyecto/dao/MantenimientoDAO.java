package com.proyecto.dao;

import com.proyecto.modelo.EntidadGenerica;

import java.util.*;

public class MantenimientoDAO {

    private static Map<String, List<EntidadGenerica>> baseDatos = new HashMap<>();

    public List<EntidadGenerica> obtener(String tipo) {
        return baseDatos.computeIfAbsent(tipo, k -> new ArrayList<>());
    }

    public void guardar(String tipo, EntidadGenerica entidad) {
        obtener(tipo).add(entidad);
    }

    public void eliminar(String tipo, EntidadGenerica entidad) {
        obtener(tipo).remove(entidad);
    }
}
