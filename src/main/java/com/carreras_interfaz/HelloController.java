package com.carreras_interfaz;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {

    @FXML
    private Label pista1;
    @FXML
    private Label pista2;
    @FXML
    private Label pista3;
    @FXML
    private Label pista4;
    @FXML
    private Label podioLabel;
    private static final int META = 1000; // 10 segmentos de 100
    private boolean carreraLanzada = false;

    @FXML
    public void initialize() {
        Circuito.setPodioLabel(podioLabel);
        // Pistas iniciales (coche al inicio + 10 guiones)
        pista1.setText(construirPistaInicial("🚗"));
        pista2.setText(construirPistaInicial("🚕"));
        pista3.setText(construirPistaInicial("🚓"));
        pista4.setText(construirPistaInicial("🏎️"));
    }

    @FXML
    protected void onHelloButtonClick() {
        if (carreraLanzada) return;
        carreraLanzada = true;

        Coche c1 = new Coche("🚗", 40, META, pista1);
        Coche c2 = new Coche("🚕", 50, META, pista2);
        Coche c3 = new Coche("🚓", 35, META, pista3);
        Coche c4 = new Coche("🏎️", 45, META, pista4);

        c1.start();
        c2.start();
        c3.start();
        c4.start();
    }

    private String construirPistaInicial(String emoji) {
        // emoji + “ | ” + 10 guiones
        StringBuilder sb = new StringBuilder();
        sb.append(emoji).append(" | ");
        for (int i = 0; i <= (META / 100); i++) {
            if (i == 0) {
                sb.append(emoji); // coche al inicio
            } else {
                sb.append("-");
            }
        }
        sb.append("  (0 / ").append(META).append(")");
        return sb.toString();
    }
}
