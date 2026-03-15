package view;

import controller.AutomovilElectricoController;
import model.AutomovilElectrico;
import javax.swing.*;
import java.awt.*;

public class VentanaBuscarElectrico extends JFrame {
    private final AutomovilElectricoController controladorElec = new AutomovilElectricoController();
    private JTextField txtId;
    private JTextArea txtResultado;

    public VentanaBuscarElectrico() { initComponents(); }

    private void initComponents() {
        setTitle("Buscar Automóvil Eléctrico"); setSize(420,350); setLocationRelativeTo(null); setResizable(false);
        JPanel panel = new JPanel(new BorderLayout(10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.add(new JLabel("ID a buscar:")); txtId = new JTextField(15);
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBackground(new Color(25,70,130)); btnBuscar.setForeground(Color.WHITE);
        btnBuscar.addActionListener(e->buscar());
        panelBusqueda.add(txtId); panelBusqueda.add(btnBuscar);
        txtResultado = new JTextArea(10,35); txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Monospaced",Font.PLAIN,13));
        txtResultado.setBorder(BorderFactory.createEtchedBorder());
        panel.add(panelBusqueda, BorderLayout.NORTH);
        panel.add(new JScrollPane(txtResultado), BorderLayout.CENTER);
        add(panel);
    }

    private void buscar() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) { JOptionPane.showMessageDialog(this,"Ingrese un ID."); return; }
        AutomovilElectrico ae = controladorElec.buscar(id);
        if (ae==null) { txtResultado.setText("No se encontró ningún automóvil eléctrico con ID: "+id); return; }
        txtResultado.setText("ID:           "+ae.getId()+"\nMarca:        "+ae.getMarca()+"\nModelo:       "+ae.getModelo()+
            "\nAño:          "+ae.getAnio()+"\nColor:        "+ae.getColor()+
            "\nPrecio:       $"+String.format("%,.0f",ae.getPrecio())+"\nAutonomía:    "+ae.getAutonomiaKm()+" km"+
            "\nT. Carga:     "+ae.getTiempoCargaHoras()+" h"+"\nBatería:      "+(ae.getBateria()!=null?ae.getBateria():"Sin batería"));
    }
}
