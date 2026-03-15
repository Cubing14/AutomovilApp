package view;

import controller.AutomovilElectricoController;
import model.AutomovilElectrico;
import observer.Observer;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaListarElectrico extends JFrame implements Observer {

    private final AutomovilElectricoController controladorElec = new AutomovilElectricoController();
    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel lblTotal;

    public VentanaListarElectrico() {
        initComponents();
        controladorElec.agregarObserver(this);
        cargarDatos();
    }

    private void initComponents() {
        setTitle("Listado de Automóviles Eléctricos");
        setSize(820, 420);
        setLocationRelativeTo(null);
        String[] columnas = {"ID","Marca","Modelo","Año","Color","Precio","Autonomía (km)","T.Carga (h)","Batería"};
        modelo = new DefaultTableModel(columnas, 0) { public boolean isCellEditable(int r,int c){return false;} };
        tabla = new JTable(modelo);
        tabla.setRowHeight(22);
        tabla.getTableHeader().setFont(new Font("Segoe UI",Font.BOLD,12));
        lblTotal = new JLabel("Total: 0 registros");
        lblTotal.setFont(new Font("Segoe UI",Font.ITALIC,12));
        lblTotal.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> { controladorElec.eliminarObserver(this); dispose(); });
        JPanel panelSur = new JPanel(new BorderLayout());
        panelSur.add(lblTotal, BorderLayout.WEST);
        panelSur.add(btnCerrar, BorderLayout.EAST);
        panelSur.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
        JLabel lblTitulo = new JLabel(" ⚡ Automóviles Eléctricos", SwingConstants.LEFT);
        lblTitulo.setFont(new Font("Segoe UI",Font.BOLD,15));
        lblTitulo.setForeground(new Color(25,70,130));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(8,10,8,10));
        add(lblTitulo, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelSur, BorderLayout.SOUTH);
    }

    private void cargarDatos() {
        modelo.setRowCount(0);
        List<AutomovilElectrico> lista = controladorElec.listar();
        for (AutomovilElectrico ae : lista)
            modelo.addRow(new Object[]{ ae.getId(), ae.getMarca(), ae.getModelo(), ae.getAnio(),
                ae.getColor(), String.format("$%,.0f", ae.getPrecio()), ae.getAutonomiaKm(),
                ae.getTiempoCargaHoras(), ae.getBateria()!=null ? ae.getBateria().toString() : "Sin batería" });
        lblTotal.setText("Total: " + lista.size() + " registros");
    }

    @Override public void actualizar() { cargarDatos(); }
}
