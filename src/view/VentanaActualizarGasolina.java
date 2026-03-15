package view;

import controller.AutomovilGasolinaController;
import model.AutomovilGasolina;
import javax.swing.*;
import java.awt.*;

public class VentanaActualizarGasolina extends JFrame {
    private final AutomovilGasolinaController controladorGas = new AutomovilGasolinaController();
    private JTextField txtIdBuscar, txtId, txtMarca, txtModelo, txtAnio, txtColor, txtPrecio, txtConsumo, txtTanque, txtCilindraje;
    private JComboBox<String> cboCombustible;
    private JPanel panelForm;

    public VentanaActualizarGasolina() { initComponents(); }

    private void initComponents() {
        setTitle("Actualizar Automóvil a Gasolina"); setSize(440,580); setLocationRelativeTo(null); setResizable(false);
        JPanel panelPrincipal = new JPanel(new BorderLayout(10,10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10,15,10,15));
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.setBorder(BorderFactory.createTitledBorder("Paso 1: Buscar"));
        txtIdBuscar = new JTextField(12);
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBackground(new Color(150,50,0)); btnBuscar.setForeground(Color.WHITE);
        btnBuscar.addActionListener(e->buscar());
        panelBusqueda.add(new JLabel("ID:")); panelBusqueda.add(txtIdBuscar); panelBusqueda.add(btnBuscar);
        panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Paso 2: Modificar datos"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4,5,4,5); gbc.fill = GridBagConstraints.HORIZONTAL;
        String[] labels = {"ID:","Marca:","Modelo:","Año:","Color:","Precio ($):","Consumo (L/100km):","Tanque (L):","Cilindraje (cc):","Combustible:"};
        cboCombustible = new JComboBox<>(new String[]{"Gasolina corriente","Gasolina extra","Premium"});
        JComponent[] fields = { txtId=new JTextField(14), txtMarca=new JTextField(14), txtModelo=new JTextField(14),
            txtAnio=new JTextField(14), txtColor=new JTextField(14), txtPrecio=new JTextField(14),
            txtConsumo=new JTextField(14), txtTanque=new JTextField(14), txtCilindraje=new JTextField(14), cboCombustible };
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
        add(panelPrincipal); setFieldsEnabled(false);
    }

    private void setFieldsEnabled(boolean b) { for (java.awt.Component c : panelForm.getComponents()) c.setEnabled(b); }

    private void buscar() {
        AutomovilGasolina ag = controladorGas.buscar(txtIdBuscar.getText().trim());
        if (ag==null) { JOptionPane.showMessageDialog(this,"No encontrado."); return; }
        txtId.setText(ag.getId()); txtMarca.setText(ag.getMarca()); txtModelo.setText(ag.getModelo());
        txtAnio.setText(String.valueOf(ag.getAnio())); txtColor.setText(ag.getColor());
        txtPrecio.setText(String.valueOf(ag.getPrecio())); txtConsumo.setText(String.valueOf(ag.getConsumoLitrosPor100Km()));
        txtTanque.setText(String.valueOf(ag.getCapacidadTanqueLitros())); txtCilindraje.setText(String.valueOf(ag.getCilindraje()));
        cboCombustible.setSelectedItem(ag.getTipoCombustible()); setFieldsEnabled(true);
    }

    private void actualizar() {
        try {
            controladorGas.actualizar(txtIdBuscar.getText().trim(), new AutomovilGasolina(
                txtId.getText().trim(), txtMarca.getText().trim(), txtModelo.getText().trim(),
                Integer.parseInt(txtAnio.getText().trim()), txtColor.getText().trim(),
                Double.parseDouble(txtPrecio.getText().trim()), Double.parseDouble(txtConsumo.getText().trim()),
                Double.parseDouble(txtTanque.getText().trim()), Integer.parseInt(txtCilindraje.getText().trim()),
                (String)cboCombustible.getSelectedItem()));
            JOptionPane.showMessageDialog(this,"Actualizado correctamente."); setFieldsEnabled(false);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,"Error en campos numéricos.","Error",JOptionPane.ERROR_MESSAGE);
        }
    }
}
