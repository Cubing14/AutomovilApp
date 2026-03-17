package view;

import controller.AutomovilElectricoController;
import controller.BateriaController;
import model.AutomovilElectrico;
import model.Bateria;
import javax.swing.*;
import java.awt.Image;
import java.awt.*;
import java.util.List;

public class VentanaAdicionarElectrico extends JFrame {

    private final AutomovilElectricoController controladorElec = new AutomovilElectricoController();
    private final BateriaController controladorBat = new BateriaController();
    private JTextField txtId, txtMarca, txtModelo, txtAnio, txtColor, txtPrecio, txtAutonomia, txtTiempoCarga;
    private JComboBox<String> cboBateria;

    public VentanaAdicionarElectrico() { initComponents(); }

    private void initComponents() {
        setTitle("Adicionar Automóvil Eléctrico");
        setSize(420, 480); setLocationRelativeTo(null); setResizable(false);
        setLayout(new BorderLayout());

        // Imagen de auto eléctrico en la parte superior
        // Escalar el ícono a 120x120 px
        ImageIcon iconElectrico = new ImageIcon("img/AutoElectrico.png");
        Image imgElectrico = iconElectrico.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        JLabel lblIcono = new JLabel(new ImageIcon(imgElectrico));
        lblIcono.setHorizontalAlignment(JLabel.CENTER);
        add(lblIcono, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15,20,15,20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5); gbc.fill = GridBagConstraints.HORIZONTAL;
        String[] labels = {"ID:","Marca:","Modelo:","Año:","Color:","Precio ($):","Autonomía (km):","T. Carga (h):","Batería:"};
        cboBateria = new JComboBox<>(); cargarBaterias();
        JComponent[] fields = { txtId=new JTextField(15), txtMarca=new JTextField(15), txtModelo=new JTextField(15),
            txtAnio=new JTextField(15), txtColor=new JTextField(15), txtPrecio=new JTextField(15),
            txtAutonomia=new JTextField(15), txtTiempoCarga=new JTextField(15), cboBateria };
        for (int i=0; i<labels.length; i++) {
            gbc.gridx=0; gbc.gridy=i; gbc.weightx=0.3; panel.add(new JLabel(labels[i]), gbc);
            gbc.gridx=1; gbc.weightx=0.7; panel.add(fields[i], gbc);
        }
        JButton btnGuardar = new JButton("Guardar"); btnGuardar.addActionListener(e->guardar());
        JButton btnLimpiar = new JButton("Limpiar"); btnLimpiar.addActionListener(e->limpiar());
        JPanel panelBtns = new JPanel(new FlowLayout(FlowLayout.CENTER,10,5));
        panelBtns.add(btnGuardar); panelBtns.add(btnLimpiar);
        gbc.gridx=0; gbc.gridy=labels.length; gbc.gridwidth=2; panel.add(panelBtns, gbc);
        add(panel, BorderLayout.CENTER);
    }

    private void cargarBaterias() {
        cboBateria.removeAllItems(); cboBateria.addItem("-- Sin batería --");
        for (Bateria b : controladorBat.listar()) cboBateria.addItem(b.getIdBateria()+" - "+b.getMarca());
    }

    private void guardar() {
        try {
            String id = txtId.getText().trim();
            if (id.isEmpty()) { JOptionPane.showMessageDialog(this,"El ID es obligatorio."); return; }
            AutomovilElectrico ae = new AutomovilElectrico();
            ae.setId(id); ae.setMarca(txtMarca.getText().trim()); ae.setModelo(txtModelo.getText().trim());
            ae.setAnio(Integer.parseInt(txtAnio.getText().trim())); ae.setColor(txtColor.getText().trim());
            ae.setPrecio(Double.parseDouble(txtPrecio.getText().trim()));
            ae.setAutonomiaKm(Double.parseDouble(txtAutonomia.getText().trim()));
            ae.setTiempoCargaHoras(Double.parseDouble(txtTiempoCarga.getText().trim()));
            if (cboBateria.getSelectedIndex()>0) {
                String idBat = ((String)cboBateria.getSelectedItem()).split(" - ")[0];
                ae.setBateria(controladorBat.buscar(idBat));
            }
            controladorElec.agregar(ae);
            JOptionPane.showMessageDialog(this,"Automóvil eléctrico guardado exitosamente.");
            limpiar();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,"Verifique los campos numéricos.","Error",JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiar() {
        txtId.setText(""); txtMarca.setText(""); txtModelo.setText(""); txtAnio.setText("");
        txtColor.setText(""); txtPrecio.setText(""); txtAutonomia.setText(""); txtTiempoCarga.setText("");
        cboBateria.setSelectedIndex(0);
    }
}