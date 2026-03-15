package view;

import controller.AutomovilGasolinaController;
import model.AutomovilGasolina;
import observer.Observer;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaListarGasolina extends JFrame implements Observer {

    private final AutomovilGasolinaController controladorGas = new AutomovilGasolinaController();
    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel lblTotal;

    public VentanaListarGasolina() {
        initComponents();
        controladorGas.agregarObserver(this);
        cargarDatos();
    }

    private void initComponents() {
        setTitle("Listado de Automóviles a Gasolina");
        setSize(820, 420);
        setLocationRelativeTo(null);
        String[] columnas = {"ID","Marca","Modelo","Año","Color","Precio","Consumo (L/100km)","Tanque (L)","Cilindraje","Combustible"};
        modelo = new DefaultTableModel(columnas, 0) { public boolean isCellEditable(int r,int c){return false;} };
        tabla = new JTable(modelo);
        tabla.setRowHeight(22);
        tabla.getTableHeader().setFont(new Font("Segoe UI",Font.BOLD,12));
        lblTotal = new JLabel("Total: 0 registros");
        lblTotal.setFont(new Font("Segoe UI",Font.ITALIC,12));
        lblTotal.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> { controladorGas.eliminarObserver(this); dispose(); });
        JPanel panelSur = new JPanel(new BorderLayout());
        panelSur.add(lblTotal, BorderLayout.WEST);
        panelSur.add(btnCerrar, BorderLayout.EAST);
        panelSur.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
        JLabel lblTitulo = new JLabel(" ⛽ Automóviles a Gasolina", SwingConstants.LEFT);
        lblTitulo.setFont(new Font("Segoe UI",Font.BOLD,15));
        lblTitulo.setForeground(new Color(150,50,0));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(8,10,8,10));
        add(lblTitulo, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelSur, BorderLayout.SOUTH);
    }

    private void cargarDatos() {
        modelo.setRowCount(0);
        List<AutomovilGasolina> lista = controladorGas.listar();
        for (AutomovilGasolina ag : lista)
            modelo.addRow(new Object[]{ ag.getId(), ag.getMarca(), ag.getModelo(), ag.getAnio(),
                ag.getColor(), String.format("$%,.0f", ag.getPrecio()), ag.getConsumoLitrosPor100Km(),
                ag.getCapacidadTanqueLitros(), ag.getCilindraje()+" cc", ag.getTipoCombustible() });
        lblTotal.setText("Total: " + lista.size() + " registros");
    }

    @Override public void actualizar() { cargarDatos(); }
}
