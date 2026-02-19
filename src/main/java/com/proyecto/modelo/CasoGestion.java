package com.proyecto.modelo;

public class CasoGestion extends Caso {

    private static int id;
    private String tipo;

    public CasoGestion(String titulo, String descripcion) {
        super(id, titulo, descripcion, descripcion, descripcion, id);
        this.tipo = "GESTION";
    }

    @Override
    public String getTipo() {
        return "GESTION";
    }
}
