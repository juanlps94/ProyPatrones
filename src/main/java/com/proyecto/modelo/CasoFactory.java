package com.proyecto.modelo;

public class CasoFactory {

    public static Caso crearCaso(String tipo, String titulo, String descripcion) {

        switch (tipo.toUpperCase()) {

            case "GESTION":
                return new CasoGestion(titulo, descripcion);

            case "FRAUDE":
                return new CasoFraude(titulo, descripcion);

            case "RECLAMO":
                return new CasoReclamo(titulo, descripcion);

            default:
                throw new IllegalArgumentException("Tipo de caso inválido");
        }
    }
}
