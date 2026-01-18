package com.espe.calculadora.controller;

import com.espe.calculadora.model.GradeManager;
import com.espe.calculadora.view.MainFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GradeController {
    private GradeManager modelo;
    private MainFrame vista;

    public GradeController(GradeManager modelo, MainFrame vista) {
        this.modelo = modelo;
        this.vista = vista;

        inicializarControlador();
    }

    private void inicializarControlador() {
        vista.agregarListenerBotonAgregar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarNota();
            }
        });

        vista.agregarListenerBotonCalcular(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcularPromedio();
            }
        });

        vista.agregarListenerBotonLimpiar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarTodo();
            }
        });

        vista.agregarListenerBotonEliminar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarNota();
            }
        });

        vista.agregarListenerBotonActualizar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarNota();
            }
        });

        vista.agregarListenerEnter(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarNota();
            }
        });
    }

    private void agregarNota() {
        try {
            String textoNota = vista.obtenerTextoNota();

            if (textoNota.trim().isEmpty()) {
                vista.mostrarMensajeError("Por favor ingrese una nota");
                return;
            }

            double nota = Double.parseDouble(textoNota);
            modelo.agregarNota(nota);

            actualizarListaNotas();
            vista.establecerTextoNota("");
            actualizarContador();

        } catch (NumberFormatException ex) {
            vista.mostrarMensajeError("Ingrese un número válido");
        } catch (IllegalArgumentException ex) {
            vista.mostrarMensajeError(ex.getMessage());
        }
    }

    private void eliminarNota() {
        int indice = vista.obtenerNotaSeleccionada();

        if (indice == -1) {
            vista.mostrarMensajeError("Seleccione una nota para eliminar");
            return;
        }

        modelo.eliminarNota(indice);
        actualizarListaNotas();
        actualizarContador();
    }

    private void actualizarNota() {
        int indice = vista.obtenerNotaSeleccionada();

        if (indice == -1) {
            vista.mostrarMensajeError("Seleccione una nota para actualizar");
            return;
        }

        try {
            String nuevaNotaStr = vista.solicitarNuevaNota();

            if (nuevaNotaStr == null || nuevaNotaStr.trim().isEmpty()) {
                return;
            }

            double nuevaNota = Double.parseDouble(nuevaNotaStr);
            modelo.actualizarNota(indice, nuevaNota);

            actualizarListaNotas();
            actualizarContador();

        } catch (NumberFormatException ex) {
            vista.mostrarMensajeError("Ingrese un número válido");
        } catch (IllegalArgumentException ex) {
            vista.mostrarMensajeError(ex.getMessage());
        }
    }

    private void calcularPromedio() {
        if (modelo.obtenerCantidadNotas() == 0) {
            vista.mostrarMensajeInfo("No hay notas para calcular");
            return;
        }

        double promedio = modelo.calcularPromedio();
        String resultado = String.format("Promedio: %.2f", promedio);
        vista.establecerPromedio(resultado);
    }

    private void actualizarContador() {
        String total = "Total de notas: " + modelo.obtenerCantidadNotas();
        vista.establecerTotalNotas(total);
    }

    private void limpiarTodo() {
        modelo.limpiarNotas();
        vista.establecerTextoNota("");
        vista.limpiarLista();
        vista.establecerPromedio("Promedio: --");
        vista.establecerTotalNotas("Total de notas: 0");
    }

    private void actualizarListaNotas() {
        vista.limpiarLista();
        int contador = 1;

        for (Double nota : modelo.obtenerNotas()) {
            String item = contador + ". Nota: " + nota;
            vista.agregarNotaALista(item);
            contador++;
        }
    }

    public void mostrarVista() {
        vista.setVisible(true);
    }
}