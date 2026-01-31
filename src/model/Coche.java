package model;

import java.util.Objects;

public class Coche implements Comparable<Coche> {

    private final String marca;
    private final String modelo;
    private final String dorsal;

    private double kilometrosRecorridos;
    private int puntosAcumulados;

    public Coche(String marca, String modelo, String dorsal) {
        this.marca = Objects.requireNonNull(marca);
        this.modelo = Objects.requireNonNull(modelo);
        this.dorsal = Objects.requireNonNull(dorsal);
        this.kilometrosRecorridos = 0.0;
        this.puntosAcumulados = 0;
    }

    public void avanzar(double km) {
        this.kilometrosRecorridos += km;
    }

    public void resetearDistancia() {
        this.kilometrosRecorridos = 0.0;
    }

    public void sumarPuntos(int puntos) {
        this.puntosAcumulados += puntos;
    }

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public String getDorsal() { return dorsal; }
    public double getKilometrosRecorridos() { return kilometrosRecorridos; }
    public int getPuntosAcumulados() { return puntosAcumulados; }

    @Override
    public int compareTo(Coche otro) {
        return Double.compare(otro.kilometrosRecorridos, this.kilometrosRecorridos);
    }
}