package view;

import controller.AutomovilElectricoController;
import controller.AutomovilGasolinaController;
import model.Automovil;
import model.AutomovilElectrico;
import model.AutomovilGasolina;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class VentanaCalcular extends JFrame {
    private final AutomovilElectricoController controladorElec = new AutomovilElectricoController();
    private final AutomovilGasolinaController  controladorGas  = new AutomovilGasolinaController();

    public VentanaCalcular() { initComponents(); }

    private void initComponents() {
        setTitle("Calcular Costo de Operación (Polimorfismo)"); setSize(750,480); setLocationRelativeTo(null);
        JLabel lblTitulo = new JLabel("🧮 Cálculo de Costo de Operación por Tipo de Automóvil", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI",Font.BOLD,14)); lblTitulo.setForeground(new Color(0,100,100));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JLabel lblDesc = new JLabel("<html><center>Eléctrico: Costo = Capacidad batería (kWh) × $800/kWh<br>Gasolina: Costo = Consumo (L/100km) × $9.500/L</center></html>", SwingConstants.CENTER);
        lblDesc.setFont(new Font("Segoe UI",Font.ITALIC,12)); lblDesc.setForeground(Color.GRAY);
        String[] cols = {"ID","Marca","Modelo","Tipo","Dato base","Costo Operación (COP)"};
        DefaultTableModel modelo = new DefaultTableModel(cols,0) { public boolean isCellEditable(int r,int c){return false;} };
        List<Automovil> todos = new ArrayList<>();
        todos.addAll(controladorElec.listar()); todos.addAll(controladorGas.listar());
        for (Automovil a : todos) {
            String datoBase = a instanceof AutomovilElectrico ?
                (((AutomovilElectrico)a).getBateria()!=null ? ((AutomovilElectrico)a).getBateria().getCapacidadKwh()+" kWh" : "Sin batería") :
                ((AutomovilGasolina)a).getConsumoLitrosPor100Km()+" L/100km";
            modelo.addRow(new Object[]{ a.getId(), a.getMarca(), a.getModelo(), a.getTipoAutomovil(),
                datoBase, String.format("$%,.0f", a.calcularCostoOperacion()) });
        }
        JTable tabla = new JTable(modelo); tabla.setRowHeight(22);
        tabla.getTableHeader().setFont(new Font("Segoe UI",Font.BOLD,12));
        tabla.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            public java.awt.Component getTableCellRendererComponent(JTable t,Object v,boolean sel,boolean foc,int row,int col) {
                super.getTableCellRendererComponent(t,v,sel,foc,row,col);
                if (!sel) setBackground("Eléctrico".equals(t.getValueAt(row,3)) ? new Color(230,245,255) : new Color(255,240,225));
                return this;
            }
        });
        double total = todos.stream().mapToDouble(Automovil::calcularCostoOperacion).sum();
        JLabel lblTotal = new JLabel("  Costo total combinado: "+String.format("$%,.0f COP",total));
        lblTotal.setFont(new Font("Segoe UI",Font.BOLD,13)); lblTotal.setForeground(new Color(0,100,0));
        lblTotal.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
        JPanel panelNorth = new JPanel(new BorderLayout());
        panelNorth.add(lblTitulo, BorderLayout.NORTH); panelNorth.add(lblDesc, BorderLayout.SOUTH);
        add(panelNorth, BorderLayout.NORTH); add(new JScrollPane(tabla), BorderLayout.CENTER); add(lblTotal, BorderLayout.SOUTH);
    }
}
