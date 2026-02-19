package com.proyecto;
import com.proyecto.vista.LoginView;
import com.proyecto.dao.ConexionBD;


public final class ProyectoPatrones {
    private ProyectoPatrones() {
    }

    
    public static void main(String[] args) {

        ConexionBD.getConnection();

        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginView().setVisible(true);
        });
   
}
}
