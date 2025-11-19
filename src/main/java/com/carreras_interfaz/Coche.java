package com.carreras_interfaz;

import javafx.application.Platform;
import javafx.scene.control.Label;

public class Coche extends Thread {
    String nombre;
    int distanciaRecorrida;
    int velocidadMaxima;
    int meta;
    Label etiqueta;

    public Coche(String nombre, int velocidadMaxima, int meta) {
        this.nombre = nombre;
        this.velocidadMaxima = velocidadMaxima;
        this.meta = meta;
        this.distanciaRecorrida = 0;
    }

    public Coche(String nombre, int velocidadMaxima, int meta, Label etiqueta) {
        this.nombre = nombre;
        this.velocidadMaxima = velocidadMaxima;
        this.meta = meta;
        this.distanciaRecorrida = 0;
        this.etiqueta = etiqueta;
        actualizarEtiqueta();
    }

    @Override
    public void run() {
        System.out.println(nombre + " ha empezado la carrera.");
        while (distanciaRecorrida < meta) {
            try {
                int tiempoEspera = (int) (Math.random() * 500) + 200;
                Thread.sleep(tiempoEspera);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            int avance = (int) (Math.random() * (velocidadMaxima + 1));
            distanciaRecorrida += avance;

            if (distanciaRecorrida >= meta) {
                distanciaRecorrida = meta;
                System.out.println(nombre + " ha llegado a la meta");

                Circuito.llegada(nombre);

                actualizarEtiqueta();
                break; // ROMPE HILO
            }

            System.out.println(nombre + " lleva recorrido: " + distanciaRecorrida + " de " + meta);
            actualizarEtiqueta();
        }
    }

    private void actualizarEtiqueta() {
        if (etiqueta == null) return;
        final String texto = construirPista();
        Platform.runLater(new Runnable() {
            @Override
            public void run() {
                etiqueta.setText(texto);
            }
        });
    }

    private String construirPista() {
        int segmentos = meta / 100;
        int pos = distanciaRecorrida / 100;
        if (pos > segmentos) pos = segmentos;

        StringBuilder sb = new StringBuilder();
        sb.append(nombre).append(" | ");

        for (int i = 0; i <= segmentos; i++) {
            if (i == pos) {
                sb.append(nombre);
            } else {
                sb.append("-");
            }
        }

        sb.append("  (").append(distanciaRecorrida).append(" / ").append(meta).append(")");
        return sb.toString();
    }

    public String getNombre() { return nombre; }
    public int getDistanciaRecorrida() { return distanciaRecorrida; }
    public int getVelocidadMaxima() { return velocidadMaxima; }
}
