package com.proyecto.vista;

import com.proyecto.modelo.Usuario;

import javax.swing.*;
import java.awt.*;

public class MainView extends JFrame {

    private Usuario usuario;

    public MainView(Usuario usuario) {
        this.usuario = usuario;

        setTitle("Sistema de Gestión de Casos");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponentes();
    }

    private void initComponentes() {

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        if(usuario.getRol().equals("ADMIN")) {

            panel.add(new JButton("Registrar Caso"));
            panel.add(new JButton("Asignar/Reasignar Casos"));
            panel.add(new JButton("Reportes"));
            panel.add(new JButton("Mantenimiento"));
            panel.add(new JButton("Alarmas"));

        } else {

            panel.add(new JButton("Mi Bandeja de Casos"));
            panel.add(new JButton("Registrar Caso"));
            panel.add(new JButton("Seguimiento"));
            panel.add(new JButton("Cerrar Caso"));
            panel.add(new JButton("Alarmas"));
        }

        add(panel);
    }
}
