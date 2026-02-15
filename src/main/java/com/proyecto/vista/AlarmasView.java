package com.proyecto.vista;

import com.proyecto.controlador.AlarmaController;
import com.proyecto.modelo.CasoInvestigacion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class AlarmasView extends JFrame {

    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JComboBox<String> cbOrden;

    private AlarmaController controller;

    public AlarmasView() {

        controller = new AlarmaController();

        setTitle("Alarmas de Casos");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponentes();
        cargar();
    }

    private void initComponentes() {

        setLayout(new BorderLayout());

        JPanel panelSuperior = new JPanel();

        cbOrden = new JComboBox<>(new String[]{
                "Más antiguos primero",
                "Más recientes primero"
        });

        JButton btnActualizar = new JButton("Actualizar");

        panelSuperior.add(new JLabel("Orden:"));
        panelSuperior.add(cbOrden);
        panelSuperior.add(btnActualizar);

        add(panelSuperior, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel(
                new String[]{"Expediente", "Investigador", "Horas sin atención"}, 0
        );

        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        btnActualizar.addActionListener(e -> cargar());
    }

    private void cargar() {

        modeloTabla.setRowCount(0);

        List<CasoInvestigacion> lista =
                controller.obtenerCasosSinAtencion(24);

        lista.sort((c1, c2) -> {
            if(cbOrden.getSelectedItem()
                    .equals("Más antiguos primero")) {
                return c1.getUltimaActualizacion()
                        .compareTo(c2.getUltimaActualizacion());
            } else {
                return c2.getUltimaActualizacion()
                        .compareTo(c1.getUltimaActualizacion());
            }
        });

        for (CasoInvestigacion c : lista) {

            Duration d = Duration.between(
                    c.getUltimaActualizacion(),
                    LocalDateTime.now()
            );

            modeloTabla.addRow(new Object[]{
                    c.getNroExpediente(),
                    c.getInvestigador(),
                    d.toHours()
            });
        }
    }
}
