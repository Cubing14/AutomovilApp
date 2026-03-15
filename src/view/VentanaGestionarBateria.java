package view;

import controller.BateriaController;
import model.Bateria;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentanaGestionarBateria extends JFrame {
    private final BateriaController controladorBat = new BateriaController();
    private JTextField txtId, txtMarca, txtCapacidad, txtCiclos, txtVoltaje;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public VentanaGestionarBateria() { initComponents(); cargarTabla(); }

    private void initComponents() {
        setTitle("Gestionar Baterías"); setSize(750,520); setLocationRelativeTo(null);
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos de la Batería"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4,6,4,6); gbc.fill = GridBagConstraints.HORIZONTAL;
        String[] labels = {"ID:","Marca:","Capacidad (kWh):","Ciclos de vida:","Voltaje (V):"};
        JTextField[] fields = { txtId=new JTextField(12), txtMarca=new JTextField(12),
            txtCapacidad=new JTextField(12), txtCiclos=new JTextField(12), txtVoltaje=new JTextField(12) };
        for (int i=0; i<labels.length; i++) {
            gbc.gridx=i%2==0?0:2; gbc.gridy=i/2; gbc.weightx=0.1; panelForm.add(new JLabel(labels[i]), gbc);
            gbc.gridx=i%2==0?1:3; gbc.weightx=0.4; panelForm.add(fields[i], gbc);
        }
        JPanel panelBtns = new JPanel(new FlowLayout(FlowLayout.CENTER,8,5));
        panelBtns.add(crearBtn("Agregar",    e->agregar()));
        panelBtns.add(crearBtn("Buscar",     e->buscar()));
        panelBtns.add(crearBtn("Actualizar", e->actualizar()));
        panelBtns.add(crearBtn("Eliminar",   e->eliminar()));
        panelBtns.add(crearBtn("Limpiar",    e->limpiar()));
        String[] cols = {"ID","Marca","Capacidad (kWh)","Ciclos de vida","Voltaje (V)"};
        modeloTabla = new DefaultTableModel(cols, 0) { public boolean isCellEditable(int r,int c){return false;} };
        tabla = new JTable(modeloTabla); tabla.setRowHeight(22);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(e->seleccionarFila());
        JPanel panelSup = new JPanel(new BorderLayout());
        panelSup.add(panelForm, BorderLayout.CENTER); panelSup.add(panelBtns, BorderLayout.SOUTH);
        add(panelSup, BorderLayout.NORTH); add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    private JButton crearBtn(String txt, java.awt.event.ActionListener al) {
        JButton b = new JButton(txt); b.setFont(new Font("Segoe UI",Font.PLAIN,12)); b.addActionListener(al); return b;
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Bateria b : controladorBat.listar())
            modeloTabla.addRow(new Object[]{b.getIdBateria(),b.getMarca(),b.getCapacidadKwh(),b.getCiclosVida(),b.getVoltaje()});
    }

    private void seleccionarFila() {
        int row = tabla.getSelectedRow(); if (row<0) return;
        txtId.setText((String)modeloTabla.getValueAt(row,0)); txtMarca.setText((String)modeloTabla.getValueAt(row,1));
        txtCapacidad.setText(String.valueOf(modeloTabla.getValueAt(row,2)));
        txtCiclos.setText(String.valueOf(modeloTabla.getValueAt(row,3)));
        txtVoltaje.setText(String.valueOf(modeloTabla.getValueAt(row,4)));
    }

    private void agregar() {
        try {
            controladorBat.agregar(new Bateria(txtId.getText().trim(), txtMarca.getText().trim(),
                Double.parseDouble(txtCapacidad.getText().trim()), Integer.parseInt(txtCiclos.getText().trim()),
                Double.parseDouble(txtVoltaje.getText().trim())));
            cargarTabla(); limpiar(); JOptionPane.showMessageDialog(this,"Batería agregada.");
        } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this,"Error en campos numéricos.","Error",JOptionPane.ERROR_MESSAGE); }
    }

    private void buscar() {
        Bateria b = controladorBat.buscar(txtId.getText().trim());
        if (b==null) { JOptionPane.showMessageDialog(this,"No encontrada."); return; }
        txtMarca.setText(b.getMarca()); txtCapacidad.setText(String.valueOf(b.getCapacidadKwh()));
        txtCiclos.setText(String.valueOf(b.getCiclosVida())); txtVoltaje.setText(String.valueOf(b.getVoltaje()));
    }

    private void actualizar() {
        try {
            boolean ok = controladorBat.actualizar(txtId.getText().trim(), new Bateria(txtId.getText().trim(),
                txtMarca.getText().trim(), Double.parseDouble(txtCapacidad.getText().trim()),
                Integer.parseInt(txtCiclos.getText().trim()), Double.parseDouble(txtVoltaje.getText().trim())));
            JOptionPane.showMessageDialog(this, ok?"Actualizada.":"No encontrada."); cargarTabla();
        } catch (NumberFormatException ex) { JOptionPane.showMessageDialog(this,"Error en campos numéricos.","Error",JOptionPane.ERROR_MESSAGE); }
    }

    private void eliminar() {
        String id = txtId.getText().trim(); if (id.isEmpty()) { JOptionPane.showMessageDialog(this,"Ingrese un ID."); return; }
        int c = JOptionPane.showConfirmDialog(this,"¿Eliminar batería "+id+"?","Confirmar",JOptionPane.YES_NO_OPTION);
        if (c==JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, controladorBat.eliminar(id)?"Eliminada.":"No encontrada.");
            cargarTabla(); limpiar();
        }
    }

    private void limpiar() { txtId.setText(""); txtMarca.setText(""); txtCapacidad.setText(""); txtCiclos.setText(""); txtVoltaje.setText(""); tabla.clearSelection(); }
}