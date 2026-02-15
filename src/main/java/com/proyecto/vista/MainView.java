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
        panel.setLayout(new GridLayout(0, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JButton btnRegistrar = new JButton("Registrar Caso");
        panel.add(btnRegistrar);

        btnRegistrar.addActionListener(e -> new RegistrarCasoAdminView().setVisible(true));
        JButton btnAsignar = new JButton("Asignar/Reasignar Casos");
        panel.add(btnAsignar);

        btnAsignar.addActionListener(e -> new AsignarCasoAdminView().setVisible(true));

        JButton btnReportes = new JButton("Reportes");
        panel.add(btnReportes);
        btnReportes.addActionListener(e -> new ReportesAdminView().setVisible(true));

         JButton btnMantenimiento = new JButton("Mantenimiento");
        panel.add(btnMantenimiento);
        btnMantenimiento.addActionListener(e -> new MantenimientoAdminView().setVisible(true));

        JButton btnAlarmas = new JButton("Alarmas");
        panel.add(btnAlarmas);
        btnAlarmas.addActionListener(e -> new AlarmasView().setVisible(true));


        if (usuario.getRol().equals("ADMIN")) {

            panel.add(btnRegistrar);
            panel.add(btnAsignar);
            panel.add(btnReportes);
            panel.add(btnMantenimiento);
            panel.add(btnAlarmas);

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
