package com.proyecto.modelo;

public class CasoReclamo extends Caso {

    private static int id;
    private String tipo;

    public CasoReclamo(String titulo, String descripcion) {
        super(id, titulo, descripcion, descripcion, descripcion, id);
        this.tipo = "RECLAMO";
    }

    @Override
    public String getTipo() {
        return "RECLAMO";
    }
}
