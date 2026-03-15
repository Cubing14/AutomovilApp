package view;

import controller.AutomovilGasolinaController;
import model.AutomovilGasolina;
import javax.swing.*;
import java.awt.*;

public class VentanaBuscarGasolina extends JFrame {
    private final AutomovilGasolinaController controladorGas = new AutomovilGasolinaController();
    private JTextField txtId;
    private JTextArea txtResultado;

    public VentanaBuscarGasolina() { initComponents(); }

    private void initComponents() {
        setTitle("Buscar Automóvil a Gasolina"); setSize(420,380); setLocationRelativeTo(null); setResizable(false);
        JPanel panel = new JPanel(new BorderLayout(10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.add(new JLabel("ID a buscar:")); txtId = new JTextField(15);
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBackground(new Color(150,50,0)); btnBuscar.setForeground(Color.WHITE);
        btnBuscar.addActionListener(e->buscar());
        panelBusqueda.add(txtId); panelBusqueda.add(btnBuscar);
        txtResultado = new JTextArea(11,35); txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Monospaced",Font.PLAIN,13));
        txtResultado.setBorder(BorderFactory.createEtchedBorder());
        panel.add(panelBusqueda, BorderLayout.NORTH);
        panel.add(new JScrollPane(txtResultado), BorderLayout.CENTER);
        add(panel);
    }

    private void buscar() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) { JOptionPane.showMessageDialog(this,"Ingrese un ID."); return; }
        AutomovilGasolina ag = controladorGas.buscar(id);
        if (ag==null) { txtResultado.setText("No se encontró ningún automóvil con ID: "+id); return; }
        txtResultado.setText("ID:           "+ag.getId()+"\nMarca:        "+ag.getMarca()+"\nModelo:       "+ag.getModelo()+
            "\nAño:          "+ag.getAnio()+"\nColor:        "+ag.getColor()+
            "\nPrecio:       $"+String.format("%,.0f",ag.getPrecio())+
            "\nConsumo:      "+ag.getConsumoLitrosPor100Km()+" L/100km"+
            "\nTanque:       "+ag.getCapacidadTanqueLitros()+" L"+
            "\nCilindraje:   "+ag.getCilindraje()+" cc"+
            "\nCombustible:  "+ag.getTipoCombustible()+
            "\n"+ag.getDescripcionCalculo());
    }
}
