package com.proyecto.vista;


import com.proyecto.controlador.ReporteController;
import com.proyecto.modelo.CasoInvestigacion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class ReportesAdminView extends JFrame {

    private JComboBox<String> cbTipoReporte;
    private JButton btnGenerar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    private ReporteController controller;

    public ReportesAdminView() {

        controller = new ReporteController();

        setTitle("Reportes - ADMIN");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponentes();
    }

    private void initComponentes() {

        setLayout(new BorderLayout());

        // Panel superior
        JPanel panelSuperior = new JPanel();

        cbTipoReporte = new JComboBox<>(new String[]{
                "Empresas con más casos",
                "Investigadores con más casos",
                "Casos con más de 3 relacionados"
        });

        btnGenerar = new JButton("Generar Reporte");

        panelSuperior.add(new JLabel("Tipo de Reporte:"));
        panelSuperior.add(cbTipoReporte);
        panelSuperior.add(btnGenerar);

        add(panelSuperior, BorderLayout.NORTH);

        // Tabla
        modeloTabla = new DefaultTableModel();
        tabla = new JTable(modeloTabla);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        btnGenerar.addActionListener(e -> generarReporte());
    }

    private void generarReporte() {

        String tipo = (String) cbTipoReporte.getSelectedItem();

        modeloTabla.setRowCount(0);
        modeloTabla.setColumnCount(0);

        switch (tipo) {

            case "Empresas con más casos":
                modeloTabla.addColumn("Empresa");
                modeloTabla.addColumn("Cantidad de Casos");

                Map<String, Long> empresas =
                        controller.empresasConMasCasos();

                for (Map.Entry<String, Long> entry : empresas.entrySet()) {
                    modeloTabla.addRow(new Object[]{
                            entry.getKey(),
                            entry.getValue()
                    });
                }
                break;

            case "Investigadores con más casos":
                modeloTabla.addColumn("Investigador");
                modeloTabla.addColumn("Cantidad de Casos");

                Map<String, Long> investigadores =
                        controller.investigadoresConMasCasos();

                for (Map.Entry<String, Long> entry : investigadores.entrySet()) {
                    modeloTabla.addRow(new Object[]{
                            entry.getKey(),
                            entry.getValue()
                    });
                }
                break;

            case "Casos con más de 3 relacionados":
                modeloTabla.addColumn("Expediente");
                modeloTabla.addColumn("Empresa");
                modeloTabla.addColumn("Relacionados");

                List<CasoInvestigacion> casos =
                        controller.casosConMasDe3Relacionados();

                for (CasoInvestigacion c : casos) {
                    modeloTabla.addRow(new Object[]{
                            c.getNroExpediente(),
                            c.getEmpresa(),
                            c.getCantidadRelacionados()
                    });
                }
                break;
        }
    }
}
