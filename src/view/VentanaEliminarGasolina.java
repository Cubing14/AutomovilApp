package view;

import controller.AutomovilGasolinaController;
import model.AutomovilGasolina;
import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

public class VentanaEliminarGasolina extends JFrame {
    private final AutomovilGasolinaController controladorGas = new AutomovilGasolinaController();
    private JTextField txtId;
    private JTable tabla;
    private DefaultTableModel modelo;

    public VentanaEliminarGasolina() { initComponents(); }

    private void initComponents() {
        setTitle("Eliminar Automóvil a Gasolina");
        setSize(820, 420);
        setLocationRelativeTo(null);
        String[] columnas = {"ID", "Marca", "Modelo", "Año", "Color", "Precio", "Cilindraje", "Combustible", "Transmisión"};
        modelo = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabla = new JTable(modelo);
        tabla.setRowHeight(22);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        JScrollPane scrollPane = new JScrollPane(tabla);
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.add(new JLabel("ID a eliminar:"));
        txtId = new JTextField(15);
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> buscar());
        panelBusqueda.add(txtId);
        panelBusqueda.add(btnBuscar);
        JButton btnEliminar = new JButton("Confirmar Eliminación");
        btnEliminar.addActionListener(e -> eliminar());
        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelSur.add(btnEliminar);
        add(panelBusqueda, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelSur, BorderLayout.SOUTH);
    }

    private void buscar() {
        modelo.setRowCount(0);
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un ID.");
            return;
        }
        AutomovilGasolina ag = controladorGas.buscar(id);
        if (ag == null) {
            JOptionPane.showMessageDialog(this, "No se encontró ningún automóvil con ID: " + id);
            return;
        }
        modelo.addRow(new Object[]{
            ag.getId(), ag.getMarca(), ag.getModelo(), ag.getAnio(), ag.getColor(),
            ag.getPrecio(), ag.getCilindraje(), ag.getTipoCombustible(), ag.getTransmision()
        });
    }

    private void eliminar() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Busque primero.");
            return;
        }
        int c = JOptionPane.showConfirmDialog(this, "¿Confirma la eliminación?", "Eliminar", JOptionPane.YES_NO_OPTION);
        if (c == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, controladorGas.eliminar(id) ? "Eliminado." : "No se pudo eliminar.");
            txtId.setText("");
            modelo.setRowCount(0);
        }
    }
}
