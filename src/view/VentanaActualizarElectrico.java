package view;

import controller.AutomovilElectricoController;
import controller.BateriaController;
import model.AutomovilElectrico;
import model.Bateria;
import javax.swing.*;
import java.awt.*;

public class VentanaActualizarElectrico extends JFrame {
    private final AutomovilElectricoController controladorElec = new AutomovilElectricoController();
    private final BateriaController controladorBat = new BateriaController();
    private JTextField txtIdBuscar, txtId, txtMarca, txtModelo, txtAnio, txtColor, txtPrecio, txtAutonomia, txtTiempoCarga;
    private JComboBox<String> cboBateria;
    private JPanel panelForm;

    public VentanaActualizarElectrico() { initComponents(); }

    private void initComponents() {
        setTitle("Actualizar Automóvil Eléctrico"); setSize(440,560); setLocationRelativeTo(null); setResizable(false);
        JPanel panelPrincipal = new JPanel(new BorderLayout(10,10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10,15,10,15));
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.setBorder(BorderFactory.createTitledBorder("Paso 1: Buscar"));
        txtIdBuscar = new JTextField(12);
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBackground(new Color(25,70,130)); btnBuscar.setForeground(Color.WHITE);
        btnBuscar.addActionListener(e->buscar());
        panelBusqueda.add(new JLabel("ID:")); panelBusqueda.add(txtIdBuscar); panelBusqueda.add(btnBuscar);
        panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Paso 2: Modificar datos"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4,5,4,5); gbc.fill = GridBagConstraints.HORIZONTAL;
        String[] labels = {"ID:","Marca:","Modelo:","Año:","Color:","Precio ($):","Autonomía (km):","T. Carga (h):","Batería:"};
        cboBateria = new JComboBox<>();
        for (Bateria b : controladorBat.listar()) cboBateria.addItem(b.getIdBateria()+" - "+b.getMarca());
        cboBateria.insertItemAt("-- Sin batería --", 0);
        JComponent[] fields = { txtId=new JTextField(14), txtMarca=new JTextField(14), txtModelo=new JTextField(14),
            txtAnio=new JTextField(14), txtColor=new JTextField(14), txtPrecio=new JTextField(14),
            txtAutonomia=new JTextField(14), txtTiempoCarga=new JTextField(14), cboBateria };
        for (int i=0; i<labels.length; i++) {
            gbc.gridx=0; gbc.gridy=i; gbc.weightx=0.3; panelForm.add(new JLabel(labels[i]), gbc);
            gbc.gridx=1; gbc.weightx=0.7; panelForm.add(fields[i], gbc);
        }
        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBackground(new Color(46,139,87)); btnActualizar.setForeground(Color.WHITE);
        btnActualizar.setFont(new Font("Segoe UI",Font.BOLD,13)); btnActualizar.addActionListener(e->actualizar());
        gbc.gridx=0; gbc.gridy=labels.length; gbc.gridwidth=2; panelForm.add(btnActualizar, gbc);
        panelPrincipal.add(panelBusqueda, BorderLayout.NORTH);
        panelPrincipal.add(new JScrollPane(panelForm), BorderLayout.CENTER);
        add(panelPrincipal);
        setFieldsEnabled(false);
    }

    private void setFieldsEnabled(boolean b) { for (java.awt.Component c : panelForm.getComponents()) c.setEnabled(b); }

    private void buscar() {
        AutomovilElectrico ae = controladorElec.buscar(txtIdBuscar.getText().trim());
        if (ae==null) { JOptionPane.showMessageDialog(this,"No encontrado."); return; }
        txtId.setText(ae.getId()); txtMarca.setText(ae.getMarca()); txtModelo.setText(ae.getModelo());
        txtAnio.setText(String.valueOf(ae.getAnio())); txtColor.setText(ae.getColor());
        txtPrecio.setText(String.valueOf(ae.getPrecio())); txtAutonomia.setText(String.valueOf(ae.getAutonomiaKm()));
        txtTiempoCarga.setText(String.valueOf(ae.getTiempoCargaHoras()));
        if (ae.getBateria()!=null) for (int i=1; i<cboBateria.getItemCount(); i++)
            if (cboBateria.getItemAt(i).startsWith(ae.getBateria().getIdBateria())) cboBateria.setSelectedIndex(i);
        setFieldsEnabled(true);
    }

    private void actualizar() {
        try {
            AutomovilElectrico ae = new AutomovilElectrico();
            ae.setId(txtId.getText().trim()); ae.setMarca(txtMarca.getText().trim()); ae.setModelo(txtModelo.getText().trim());
            ae.setAnio(Integer.parseInt(txtAnio.getText().trim())); ae.setColor(txtColor.getText().trim());
            ae.setPrecio(Double.parseDouble(txtPrecio.getText().trim()));
            ae.setAutonomiaKm(Double.parseDouble(txtAutonomia.getText().trim()));
            ae.setTiempoCargaHoras(Double.parseDouble(txtTiempoCarga.getText().trim()));
            if (cboBateria.getSelectedIndex()>0) {
                String idBat = ((String)cboBateria.getSelectedItem()).split(" - ")[0];
                ae.setBateria(controladorBat.buscar(idBat));
            }
            controladorElec.actualizar(txtIdBuscar.getText().trim(), ae);
            JOptionPane.showMessageDialog(this,"Actualizado correctamente."); setFieldsEnabled(false);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,"Error en campos numéricos.","Error",JOptionPane.ERROR_MESSAGE);
        }
    }
}
