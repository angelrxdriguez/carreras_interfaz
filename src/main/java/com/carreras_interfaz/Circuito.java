package com.carreras_interfaz;

import javafx.application.Platform;
import javafx.scene.control.Label;

public class Circuito {

    private static final int TOTAL_COCHES = 4;
    private static int posicion = 1;
    private static Label podioLabel;

    private static String[] podio = new String[TOTAL_COCHES];

    public static void setPodioLabel(Label label) {
        podioLabel = label;
    }

    public static synchronized void llegada(String nombre) {
        if (posicion <= TOTAL_COCHES) {
            final int posActual = posicion;
            final int indice = posActual - 1;

            podio[indice] = nombre + " ha quedado en posición " + posActual;
            System.out.println(podio[indice]);

            if (posActual == TOTAL_COCHES && podioLabel != null) {
                Platform.runLater(new Runnable() {
                    @Override
                    public void run() {
                        StringBuilder sb = new StringBuilder();
                        sb.append("PODIO FINAL:\n");
                        for (int i = 0; i < TOTAL_COCHES; i++) {
                            sb.append(podio[i]).append("\n");
                        }
                        podioLabel.setText(sb.toString());
                    }
                });
            }

            posicion++;
        }
    }
}
