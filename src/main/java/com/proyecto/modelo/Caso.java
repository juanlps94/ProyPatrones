package com.proyecto.modelo;

public class Caso {

    protected int id;
    private String titulo;
    private String descripcion;
    private String estado;
    private String fechaCreacion;
    private Integer usuarioId; // Puede ser null si no está asignado

    // Constructor vacío
    public Caso() {
    }

    // Constructor completo
    public Caso(int id, String titulo, String descripcion,
                String estado, String fechaCreacion, Integer usuarioId) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
        this.usuarioId = usuarioId;
    }

    // GETTERS

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public Integer getUsuarioId() {
        return usuarioId;
    }

    // SETTERS

    public void setId(int id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public void setUsuarioId(Integer usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getTipo() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getTipo'");
    }
}
