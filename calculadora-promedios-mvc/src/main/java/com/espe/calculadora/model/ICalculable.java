package com.espe.calculadora.model;

public interface ICalculable {
    void agregarNota(double nota);
    double calcularPromedio();
    void limpiarNotas();
    int obtenerCantidadNotas();
}