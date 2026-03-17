package view;

import controller.AutomovilElectricoController;
import model.AutomovilElectrico;
import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

public class VentanaBuscarElectrico extends JFrame {
    private final AutomovilElectricoController controladorElec = new AutomovilElectricoController();
    private JTextField txtId;
    private JTable tabla;
    private DefaultTableModel modelo;

    public VentanaBuscarElectrico() { initComponents(); }

    private void initComponents() {
        setTitle("Buscar Automóvil Eléctrico"); setSize(820, 420); setLocationRelativeTo(null); setResizable(false);
        JPanel panel = new JPanel(new BorderLayout(10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.add(new JLabel("ID a buscar:")); txtId = new JTextField(15);
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBackground(new Color(25,70,130)); btnBuscar.setForeground(Color.WHITE);
        btnBuscar.addActionListener(e->buscar());
        panelBusqueda.add(txtId); panelBusqueda.add(btnBuscar);
        add(panelBusqueda, BorderLayout.NORTH);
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
        add(scrollPane, BorderLayout.CENTER);
    }

    private void buscar() {
        modelo.setRowCount(0);
        String id = txtId.getText().trim();
        if (id.isEmpty()) { JOptionPane.showMessageDialog(this,"Ingrese un ID."); return; }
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
}
