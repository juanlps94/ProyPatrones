package com.proyecto.vista;


import com.proyecto.controlador.MantenimientoController;
import com.proyecto.modelo.EntidadGenerica;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MantenimientoAdminView extends JFrame {

    private JComboBox<String> cbEntidad;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JTextField txtNombre;

    private MantenimientoController controller;
    private List<EntidadGenerica> listaActual;

    public MantenimientoAdminView() {

        controller = new MantenimientoController();

        setTitle("Mantenimiento de Entidades");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponentes();
    }

    private void initComponentes() {

        setLayout(new BorderLayout());

        JPanel panelSuperior = new JPanel();

        cbEntidad = new JComboBox<>(new String[]{
                "Investigadores",
                "Empresas",
                "Tipo Irregularidad",
                "Subtipo Irregularidad",
                "Procedencia Casos"
        });

        JButton btnCargar = new JButton("Cargar");

        panelSuperior.add(new JLabel("Entidad:"));
        panelSuperior.add(cbEntidad);
        panelSuperior.add(btnCargar);

        add(panelSuperior, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel(new String[]{"Nombre"}, 0);
        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel panelInferior = new JPanel();

        txtNombre = new JTextField(20);
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEliminar = new JButton("Eliminar");

        panelInferior.add(new JLabel("Nombre:"));
        panelInferior.add(txtNombre);
        panelInferior.add(btnAgregar);
        panelInferior.add(btnEliminar);

        add(panelInferior, BorderLayout.SOUTH);

        btnCargar.addActionListener(e -> cargar());
        btnAgregar.addActionListener(e -> agregar());
        btnEliminar.addActionListener(e -> eliminar());
    }

    private void cargar() {

        modeloTabla.setRowCount(0);

        String tipo = (String) cbEntidad.getSelectedItem();
        listaActual = controller.obtener(tipo);

        for (EntidadGenerica e : listaActual) {
            modeloTabla.addRow(new Object[]{e.getNombre()});
        }
    }

    private void agregar() {

        String tipo = (String) cbEntidad.getSelectedItem();
        String nombre = txtNombre.getText();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar un nombre");
            return;
        }

        controller.agregar(tipo, nombre);
        txtNombre.setText("");
        cargar();
    }

    private void eliminar() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro");
            return;
        }

        controller.eliminar(
                (String) cbEntidad.getSelectedItem(),
                listaActual.get(fila)
        );

        cargar();
    }
}
