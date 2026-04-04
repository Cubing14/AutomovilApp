package view;

import controller.AutomovilElectricoController;
import model.AutomovilElectrico;
import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

public class VentanaEliminarElectrico extends JFrame {
    private final AutomovilElectricoController controladorElec = new AutomovilElectricoController();
    private JTextField txtId;
    private JTable tabla;
    private DefaultTableModel modelo;

    public VentanaEliminarElectrico() { initComponents(); }

    private void initComponents() {
        setTitle("Eliminar Automóvil Eléctrico");
        setSize(820, 420);
        setLocationRelativeTo(null);
        String[] columnas = {"ID", "Marca", "Modelo", "Año", "Color", "Precio", "Autonomía (km)", "T.Carga (h)", "Batería"};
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
        AutomovilElectrico ae = controladorElec.buscar(id);
        if (ae == null) {
            JOptionPane.showMessageDialog(this, "No se encontró ningún automóvil eléctrico con ID: " + id);
            return;
        }
        modelo.addRow(new Object[]{
            ae.getId(), ae.getMarca(), ae.getModelo(), ae.getAnio(), ae.getColor(),
            ae.getPrecio(), ae.getAutonomiaKm(), ae.getTiempoCargaHoras(),
            ae.getBateria() != null ? ae.getBateria() : "Sin batería"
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
            JOptionPane.showMessageDialog(this, controladorElec.eliminar(id) ? "Eliminado." : "No se pudo eliminar.");
            txtId.setText("");
            modelo.setRowCount(0);
        }
    }
}
