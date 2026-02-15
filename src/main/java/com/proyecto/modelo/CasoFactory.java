package com.proyecto.modelo;

public class CasoFactory {

    public static CasoInvestigacion crearCaso(String tipo) {

        switch (tipo) {
            case "Gestión":
                return new CasoGestion();

            case "Reclamo":
                return new CasoReclamo();

            case "Caso":
                return new CasoFraude();

            default:
                throw new IllegalArgumentException("Tipo no válido");
        }
    }

    
}
