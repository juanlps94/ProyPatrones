package com.proyecto.modelo;

import java.time.LocalDate;

public abstract class CasoInvestigacion {

    protected String nroExpediente;
    protected String investigador;
    protected LocalDate fechaInicio;
    protected String tipoIrregularidad;
    protected String subtipoIrregularidad;
    protected String descripcion;
    protected EstadoCaso estado;
    protected String empresa;
    protected int cantidadRelacionados;
    protected java.time.LocalDateTime ultimaActualizacion;
    private int id;
    private String titulo;
    private int investigadorId;

    public CasoInvestigacion(int id, String titulo, String descripcion, String estado, int investigadorId) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = EstadoCaso.valueOf(estado);
        this.investigadorId = investigadorId;
    }

    public void setNroExpediente(String nroExpediente) {
        this.nroExpediente = nroExpediente;
    }

    public void setInvestigador(String investigador) {
        this.investigador = investigador;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public void setTipoIrregularidad(String tipoIrregularidad) {
        this.tipoIrregularidad = tipoIrregularidad;
    }

    public void setSubtipoIrregularidad(String subtipoIrregularidad) {
        this.subtipoIrregularidad = subtipoIrregularidad;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstadoNombre() {
        return estado.getNombre();
    }

    public void cambiarEstado(EstadoCaso nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public String getNroExpediente() {
        return nroExpediente;
    }

    public String getInvestigador() {
        return investigador;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public int getCantidadRelacionados() {
        return cantidadRelacionados;
    }

    public void setCantidadRelacionados(int cantidadRelacionados) {
        this.cantidadRelacionados = cantidadRelacionados;
    }

    public void reasignarInvestigador(String nuevoInvestigador) {
        this.investigador = nuevoInvestigador;
    }

    public void actualizarFecha() {
        this.ultimaActualizacion = java.time.LocalDateTime.now();
    }

    public java.time.LocalDateTime getUltimaActualizacion() {
        return ultimaActualizacion;
    }
}
