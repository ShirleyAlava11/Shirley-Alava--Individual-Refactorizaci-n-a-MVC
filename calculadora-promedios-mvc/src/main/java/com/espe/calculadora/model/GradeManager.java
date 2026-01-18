package com.espe.calculadora.model;

import java.util.ArrayList;
import java.util.List;

public class GradeManager implements ICalculable {
    private List<Double> notas;

    public GradeManager() {
        this.notas = new ArrayList<>();
    }

    @Override
    public void agregarNota(double nota) {
        if (nota >= 0 && nota <= 20) {
            notas.add(nota);
        } else {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 20");
        }
    }

    @Override
    public double calcularPromedio() {
        if (notas.isEmpty()) {
            return 0.0;
        }
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.size();
    }

    @Override
    public void limpiarNotas() {
        notas.clear();
    }

    @Override
    public int obtenerCantidadNotas() {
        return notas.size();
    }

    public List<Double> obtenerNotas() {
        return new ArrayList<>(notas);
    }

    public void eliminarNota(int indice) {
        if (indice >= 0 && indice < notas.size()) {
            notas.remove(indice);
        }
    }

    public void actualizarNota(int indice, double nuevaNota) {
        if (indice >= 0 && indice < notas.size()) {
            if (nuevaNota >= 0 && nuevaNota <= 20) {
                notas.set(indice, nuevaNota);
            } else {
                throw new IllegalArgumentException("La nota debe estar entre 0 y 20");
            }
        }
    }
}