package com.espe.calculadora.view;

import javax.swing.*;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {
    private JTextField txtNota;
    private JButton btnAgregar;
    private JButton btnCalcular;
    private JButton btnLimpiar;
    private JButton btnEliminar;
    private JButton btnActualizar;
    private JList<String> listaNotas;
    private JLabel lblResultado;
    private JLabel lblPromedio;
    private JPanel Calculadora;

    private DefaultListModel<String> modeloLista;

    public MainFrame() {
        setContentPane(Calculadora);
        setTitle("Calculadora de Promedios - MVC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(550, 450);
        setLocationRelativeTo(null);

        modeloLista = new DefaultListModel<>();
        listaNotas.setModel(modeloLista);
        listaNotas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }


    // Métodos GET
    public String obtenerTextoNota() {
        return txtNota.getText();
    }

    public int obtenerNotaSeleccionada() {
        return listaNotas.getSelectedIndex();
    }

    // Métodos SET
    public void establecerTextoNota(String texto) {
        txtNota.setText(texto);
    }

    public void limpiarLista() {
        modeloLista.clear();
    }

    public void agregarNotaALista(String nota) {
        modeloLista.addElement(nota);
    }

    public void establecerPromedio(String promedio) {
        lblPromedio.setText(promedio);
    }

    public void establecerTotalNotas(String total) {
        lblResultado.setText(total);
    }

    public void mostrarMensajeError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public void mostrarMensajeInfo(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    public String solicitarNuevaNota() {
        return JOptionPane.showInputDialog(this, "Ingrese la nueva nota (0-20):", "Actualizar Nota", JOptionPane.QUESTION_MESSAGE);
    }

    // Registrar listeners
    public void agregarListenerBotonAgregar(ActionListener listener) {
        btnAgregar.addActionListener(listener);
    }

    public void agregarListenerBotonCalcular(ActionListener listener) {
        btnCalcular.addActionListener(listener);
    }

    public void agregarListenerBotonLimpiar(ActionListener listener) {
        btnLimpiar.addActionListener(listener);
    }

    public void agregarListenerBotonEliminar(ActionListener listener) {
        btnEliminar.addActionListener(listener);
    }

    public void agregarListenerBotonActualizar(ActionListener listener) {
        btnActualizar.addActionListener(listener);
    }

    public void agregarListenerEnter(ActionListener listener) {
        txtNota.addActionListener(listener);
    }
}