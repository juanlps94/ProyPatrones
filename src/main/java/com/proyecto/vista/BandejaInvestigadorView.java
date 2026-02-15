package com.proyecto.vista;

import com.proyecto.controlador.InvestigadorController;
import com.proyecto.modelo.CasoInvestigacion;
import com.proyecto.modelo.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BandejaInvestigadorView extends JFrame {

    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private Usuario usuario;
    private InvestigadorController controller;
    private List<CasoInvestigacion> lista;

    public BandejaInvestigadorView(Usuario usuario) {

        this.usuario = usuario;
        controller = new InvestigadorController();

        setTitle("Mi Bandeja de Casos");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponentes();
        cargarCasos();
    }

    private void initComponentes() {

        setLayout(new BorderLayout());

        modeloTabla = new DefaultTableModel(
                new String[]{"Expediente", "Estado"}, 0
        );

        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();

        JButton btnSeguimiento = new JButton("Seguimiento");
        JButton btnCerrar = new JButton("Cerrar Caso");

        panelBotones.add(btnSeguimiento);
        panelBotones.add(btnCerrar);

        add(panelBotones, BorderLayout.SOUTH);

        btnSeguimiento.addActionListener(e -> abrirSeguimiento());
        btnCerrar.addActionListener(e -> cerrarCaso());
    }

    private void cargarCasos() {

        modeloTabla.setRowCount(0);

        lista = controller.obtenerMisCasos(usuario.getUsername());

        for (CasoInvestigacion c : lista) {
            modeloTabla.addRow(new Object[]{
                    c.getNroExpediente(),
                    c.getEstadoNombre()
            });
        }
    }

    private void abrirSeguimiento() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un caso");
            return;
        }

        new SeguimientoView(lista.get(fila)).setVisible(true);
    }

    private void cerrarCaso() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un caso");
            return;
        }

        new CierreCasoView(lista.get(fila)).setVisible(true);
    }
}
