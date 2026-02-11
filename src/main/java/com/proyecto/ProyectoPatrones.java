package com.proyecto;
import com.proyecto.vista.LoginView;

public final class ProyectoPatrones {
    private ProyectoPatrones() {
    }
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginView().setVisible(true);
        });
   
}
}
