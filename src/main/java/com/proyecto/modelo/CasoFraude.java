package com.proyecto.modelo;

public class CasoFraude extends Caso {

    private static int id;
    private String tipo;

    public CasoFraude(String titulo, String descripcion) {
        super(id, titulo, descripcion, descripcion, descripcion, id);
        this.tipo = "FRAUDE";
    }

    @Override
    public String getTipo() {
        return "FRAUDE";
    }
}
