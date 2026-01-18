package com.espe.calculadora;

import com.espe.calculadora.controller.GradeController;
import com.espe.calculadora.model.GradeManager;
import com.espe.calculadora.view.MainFrame;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GradeManager modelo = new GradeManager();
            MainFrame vista = new MainFrame();
            GradeController controlador = new GradeController(modelo, vista);
            controlador.mostrarVista();
        });
    }
}
