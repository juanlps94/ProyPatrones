package com.proyecto.modelo;

public class HistorialAsignacion {

    private int id;
    private int casoId;
    private int usuarioId;
    private String fechaAsignacion;

    public HistorialAsignacion(int id, int casoId, int usuarioId, String fechaAsignacion) {
        this.id = id;
        this.casoId = casoId;
        this.usuarioId = usuarioId;
        this.fechaAsignacion = fechaAsignacion;
    }

    public int getId() { return id; }
    public int getCasoId() { return casoId; }
    public int getUsuarioId() { return usuarioId; }
    public String getFechaAsignacion() { return fechaAsignacion; }
}
