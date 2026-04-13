/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import Controlador.CuentaController;
import javax.swing.*;

public class VistaCuenta extends JFrame {

    private CuentaController controller;

    private JTextField txtNumero;
    private JTextField txtMonto;
    private JTextArea areaResultado;

    public VistaCuenta(CuentaController controller) {

        this.controller = controller;

        setTitle("Banco");
        setSize(350, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Campos
        txtNumero = new JTextField();
        txtNumero.setBounds(100, 20, 150, 25);
        add(txtNumero);

        txtMonto = new JTextField();
        txtMonto.setBounds(100, 60, 150, 25);
        add(txtMonto);

        // Labels
        add(new JLabel("Cuenta:")).setBounds(20, 20, 80, 25);
        add(new JLabel("Monto:")).setBounds(20, 60, 80, 25);

        // Botones
        JButton btnConsignar = new JButton("Consignar");
        btnConsignar.setBounds(20, 100, 130, 30);
        add(btnConsignar);

        JButton btnRetirar = new JButton("Retirar");
        btnRetirar.setBounds(170, 100, 130, 30);
        add(btnRetirar);

        JButton btnMostrar = new JButton("Mostrar");
        btnMostrar.setBounds(90, 140, 150, 30);
        add(btnMostrar);

        // Área
        areaResultado = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaResultado);
        scroll.setBounds(20, 180, 280, 70);
        add(scroll);

        // Eventos
        btnConsignar.addActionListener(e -> {
            controller.consignar(txtNumero.getText(),
                    Double.parseDouble(txtMonto.getText()));
            areaResultado.setText("Consignación hecha");
        });

        btnRetirar.addActionListener(e -> {
            controller.retirar(txtNumero.getText(),
                    Double.parseDouble(txtMonto.getText()));
            areaResultado.setText("Retiro hecho");
        });

        btnMostrar.addActionListener(e -> {
            areaResultado.setText(controller.mostrarCuentas());
        });
    }
}