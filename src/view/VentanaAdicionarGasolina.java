package view;

import controller.AutomovilGasolinaController;
import model.AutomovilGasolina;
import javax.swing.*;
import java.awt.Image;
import java.awt.*;

public class VentanaAdicionarGasolina extends JFrame {

    private final AutomovilGasolinaController controladorGas = new AutomovilGasolinaController();
    private JTextField txtId, txtMarca, txtModelo, txtAnio, txtColor, txtPrecio, txtConsumo, txtTanque, txtCilindraje;
    private JComboBox<String> cboCombustible;

    public VentanaAdicionarGasolina() { initComponents(); }

    private void initComponents() {
        setTitle("Adicionar Automóvil a Gasolina");
        setSize(420,500); setLocationRelativeTo(null); setResizable(false);
        setLayout(new BorderLayout());

        // Imagen de auto a gasolina en la parte superior
        // Escalar el ícono a 120x120 px
        ImageIcon iconGasolina = new ImageIcon("img/AutoCombustion.png");
        Image imgGasolina = iconGasolina.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        JLabel lblIcono = new JLabel(new ImageIcon(imgGasolina));
        lblIcono.setHorizontalAlignment(JLabel.CENTER);
        add(lblIcono, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15,20,15,20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5); gbc.fill = GridBagConstraints.HORIZONTAL;
        String[] labels = {"ID:","Marca:","Modelo:","Año:","Color:","Precio ($):","Consumo (L/100km):","Tanque (L):","Cilindraje (cc):","Combustible:"};
        cboCombustible = new JComboBox<>(new String[]{"Gasolina corriente","Gasolina extra","Premium"});
        JComponent[] fields = { txtId=new JTextField(15), txtMarca=new JTextField(15), txtModelo=new JTextField(15),
            txtAnio=new JTextField(15), txtColor=new JTextField(15), txtPrecio=new JTextField(15),
            txtConsumo=new JTextField(15), txtTanque=new JTextField(15), txtCilindraje=new JTextField(15), cboCombustible };
        for (int i=0; i<labels.length; i++) {
            gbc.gridx=0; gbc.gridy=i; gbc.weightx=0.3; panel.add(new JLabel(labels[i]), gbc);
            gbc.gridx=1; gbc.weightx=0.7; panel.add(fields[i], gbc);
        }
        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(205,92,0)); btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Segoe UI",Font.BOLD,13)); btnGuardar.addActionListener(e->guardar());
        JButton btnLimpiar = new JButton("Limpiar"); btnLimpiar.addActionListener(e->limpiar());
        JPanel panelBtns = new JPanel(new FlowLayout(FlowLayout.CENTER,10,5));
        panelBtns.add(btnGuardar); panelBtns.add(btnLimpiar);
        gbc.gridx=0; gbc.gridy=labels.length; gbc.gridwidth=2; panel.add(panelBtns, gbc);
        add(panel, BorderLayout.CENTER);
    }

    private void guardar() {
        try {
            String id = txtId.getText().trim();
            if (id.isEmpty()) { JOptionPane.showMessageDialog(this,"El ID es obligatorio."); return; }
            controladorGas.agregar(new AutomovilGasolina(id, txtMarca.getText().trim(), txtModelo.getText().trim(),
                Integer.parseInt(txtAnio.getText().trim()), txtColor.getText().trim(),
                Double.parseDouble(txtPrecio.getText().trim()), Double.parseDouble(txtConsumo.getText().trim()),
                Double.parseDouble(txtTanque.getText().trim()), Integer.parseInt(txtCilindraje.getText().trim()),
                (String)cboCombustible.getSelectedItem()));
            JOptionPane.showMessageDialog(this,"Automóvil a gasolina guardado exitosamente.");
            limpiar();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,"Verifique los campos numéricos.","Error",JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiar() {
        txtId.setText(""); txtMarca.setText(""); txtModelo.setText(""); txtAnio.setText("");
        txtColor.setText(""); txtPrecio.setText(""); txtConsumo.setText(""); txtTanque.setText("");
        txtCilindraje.setText(""); cboCombustible.setSelectedIndex(0);
    }
}
