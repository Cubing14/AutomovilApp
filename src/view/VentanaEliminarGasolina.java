package view;

import controller.AutomovilGasolinaController;
import model.AutomovilGasolina;
import javax.swing.*;
import java.awt.*;

public class VentanaEliminarGasolina extends JFrame {
    private final AutomovilGasolinaController controladorGas = new AutomovilGasolinaController();
    private JTextField txtId;
    private JTextArea txtInfo;

    public VentanaEliminarGasolina() { initComponents(); }

    private void initComponents() {
        setTitle("Eliminar Automóvil a Gasolina"); setSize(420,300); setLocationRelativeTo(null); setResizable(false);
        JPanel panel = new JPanel(new BorderLayout(10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.add(new JLabel("ID a eliminar:")); txtId = new JTextField(12);
        JButton btnBuscar = new JButton("Buscar"); btnBuscar.addActionListener(e->buscar());
        panelBusqueda.add(txtId); panelBusqueda.add(btnBuscar);
        txtInfo = new JTextArea(6,30); txtInfo.setEditable(false);
        txtInfo.setFont(new Font("Monospaced",Font.PLAIN,12));
        JButton btnEliminar = new JButton("Confirmar Eliminación");
        btnEliminar.setBackground(new Color(200,0,0)); btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFont(new Font("Segoe UI",Font.BOLD,13)); btnEliminar.addActionListener(e->eliminar());
        panel.add(panelBusqueda, BorderLayout.NORTH);
        panel.add(new JScrollPane(txtInfo), BorderLayout.CENTER);
        panel.add(btnEliminar, BorderLayout.SOUTH);
        add(panel);
    }

    private void buscar() {
        AutomovilGasolina ag = controladorGas.buscar(txtId.getText().trim());
        if (ag==null) { txtInfo.setText("No encontrado."); return; }
        txtInfo.setText("ID: "+ag.getId()+"\nMarca: "+ag.getMarca()+"\nModelo: "+ag.getModelo()+"\nAño: "+ag.getAnio()+"\n\n¿Desea eliminar este registro?");
    }

    private void eliminar() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) { JOptionPane.showMessageDialog(this,"Busque primero."); return; }
        int c = JOptionPane.showConfirmDialog(this,"¿Confirma la eliminación?","Eliminar",JOptionPane.YES_NO_OPTION);
        if (c==JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, controladorGas.eliminar(id) ? "Eliminado." : "No se pudo eliminar.");
            txtId.setText(""); txtInfo.setText("");
        }
    }
}
