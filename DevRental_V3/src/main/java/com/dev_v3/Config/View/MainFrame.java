package com.dev_v3.Config.View;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainFrame extends JFrame {
    // Campos nuevos
    public JTextField txtPlate = new JTextField();
    public JTextField txtBrand = new JTextField();
    public JTextField txtOwnerName = new JTextField();
    public JTextField txtID = new JTextField(); // Cédula
    public JTextField txtEmail = new JTextField();
    public JTextField txtHours = new JTextField("1");
    public JComboBox<String> comboType = new JComboBox<>(new String[]{"Car", "Motorcycle"});

    public JButton btnSave = new JButton("Registrar Alquiler");
    public DefaultListModel<String> listModel = new DefaultListModel<>();
    public JList<String> vehicleList = new JList<>(listModel);

    public MainFrame() {
        setTitle("DevRental - Sistema Integral de Alquiler");
        setSize(550, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Panel de Formulario con diseño mejorado
        JPanel panelForm = new JPanel(new GridLayout(8, 2, 10, 10));
        panelForm.setBorder(new EmptyBorder(20, 20, 20, 20));
        panelForm.setBackground(new Color(245, 245, 245)); // Gris muy claro

        // Estilo de etiquetas
        addLabel(panelForm, "Cédula Cliente:"); panelForm.add(txtID);
        addLabel(panelForm, "Nombre Completo:"); panelForm.add(txtOwnerName);
        addLabel(panelForm, "Correo Electrónico:"); panelForm.add(txtEmail);
        addLabel(panelForm, "Placa Vehículo:"); panelForm.add(txtPlate);
        addLabel(panelForm, "Marca:"); panelForm.add(txtBrand);
        addLabel(panelForm, "Tipo:"); panelForm.add(comboType);
        addLabel(panelForm, "Horas de Alquiler:"); panelForm.add(txtHours);

        // Botón con color
        btnSave.setBackground(new Color(40, 167, 69)); // Verde éxito
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelForm.add(new JLabel("Precio fijo: $40/hora"));
        panelForm.add(btnSave);

        // Lista con título
        JPanel panelList = new JPanel(new BorderLayout());
        panelList.setBorder(new EmptyBorder(0, 20, 20, 20));
        panelList.add(new JLabel("Registros Actuales:", SwingConstants.LEFT), BorderLayout.NORTH);
        vehicleList.setFont(new Font("Monospaced", Font.PLAIN, 12));
        panelList.add(new JScrollPane(vehicleList), BorderLayout.CENTER);

        add(panelForm, BorderLayout.NORTH);
        add(panelList, BorderLayout.CENTER);

        setLocationRelativeTo(null); // Centrar ventana
    }

    private void addLabel(JPanel panel, String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        panel.add(label);
    }
}