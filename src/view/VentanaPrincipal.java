package view;

import javax.swing.*;
import java.awt.Image;
import java.awt.*;


public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        initComponents();
    }

    private void initComponents() {
        setTitle("AutoGestión S.A.S - Sistema de Gestión de Automóviles");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 450);
        setLocationRelativeTo(null);

        // Panel central
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBackground(new Color(240, 248, 255));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(30, 40, 40, 40));

        // Logo en la parte superior
        // Escalar el logo a 180x80 px
        ImageIcon iconLogo = new ImageIcon("img/Consesionaria.png");
        Image imgLogo = iconLogo.getImage().getScaledInstance(180, 80, Image.SCALE_SMOOTH);
        JLabel lblLogo = new JLabel(new ImageIcon(imgLogo));
        lblLogo.setAlignmentX(CENTER_ALIGNMENT);
        panelCentral.add(lblLogo);

        JLabel lblTitulo = new JLabel("Sistema de Gestión de Automóviles", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitulo.setForeground(new Color(25, 70, 130));
        lblTitulo.setAlignmentX(CENTER_ALIGNMENT);

        panelCentral.add(lblTitulo);

        // ── Menú ─────────────────────────────────────────────────────────────
        JMenuBar menuBar = new JMenuBar();

        JMenu menuElectrico = new JMenu("Eléctrico");
        addItem(menuElectrico, "Adicionar",      e -> new VentanaAdicionarElectrico().setVisible(true));
        addItem(menuElectrico, "Buscar",         e -> new VentanaBuscarElectrico().setVisible(true));
        addItem(menuElectrico, "Actualizar",     e -> new VentanaActualizarElectrico().setVisible(true));
        addItem(menuElectrico, "Eliminar",       e -> new VentanaEliminarElectrico().setVisible(true));
        addItem(menuElectrico, "Listar",         e -> new VentanaListarElectrico().setVisible(true));
        addItem(menuElectrico, "Calcular Costo", e -> new VentanaCalcular().setVisible(true));

        JMenu menuGasolina = new JMenu("Gasolina");
        addItem(menuGasolina, "Adicionar",      e -> new VentanaAdicionarGasolina().setVisible(true));
        addItem(menuGasolina, "Buscar",         e -> new VentanaBuscarGasolina().setVisible(true));
        addItem(menuGasolina, "Actualizar",     e -> new VentanaActualizarGasolina().setVisible(true));
        addItem(menuGasolina, "Eliminar",       e -> new VentanaEliminarGasolina().setVisible(true));
        addItem(menuGasolina, "Listar",         e -> new VentanaListarGasolina().setVisible(true));
        addItem(menuGasolina, "Calcular Costo", e -> new VentanaCalcular().setVisible(true));

        JMenu menuBateria = new JMenu("Batería");
        addItem(menuBateria, "Gestionar Baterías", e -> new VentanaGestionarBateria().setVisible(true));

        JMenu menuAyuda = new JMenu("Ayuda");
        JMenuItem itemAcerca = new JMenuItem("Acerca de...");
        itemAcerca.addActionListener(e -> mostrarAcercaDe());
        menuAyuda.add(itemAcerca);

        menuBar.add(menuElectrico);
        menuBar.add(menuGasolina);
        menuBar.add(menuBateria);
        menuBar.add(menuAyuda);
        setJMenuBar(menuBar);

        add(panelCentral, BorderLayout.CENTER);
    }

    private void addItem(JMenu menu, String texto, java.awt.event.ActionListener action) {
        JMenuItem item = new JMenuItem(texto);
        item.addActionListener(action);
        menu.add(item);
    }

    private void mostrarAcercaDe() {
        JOptionPane.showMessageDialog(this,
            "<html><center>" +
            "<b style='font-size:14px'>Sistema de Gestión de Automóviles</b><br><br>" +
            "Desarrollo de Aplicaciones Empresariales<br>" +
            "Universidad de Ibagué &mdash; 2026A<br><br>" +
            "<b>Integrantes:</b><br>" +
            "Yaser Rondon<br>Ismael Cardozo<br>Juan Mancipe<br><br>" +
            "Versión 1.0.0</center></html>",
            "Acerca de", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) {}
            new VentanaPrincipal().setVisible(true);
        });
    }
}