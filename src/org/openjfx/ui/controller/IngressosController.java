package org.openjfx.ui.controller;

import javafx.fxml.FXML;
import org.openjfx.service.GerenciadorCinema;

public class IngressosController {
    private GerenciadorCinema gerenciadorCinema;

    public void setGerenciadorCinema(GerenciadorCinema gerenciadorCinema) {
        this.gerenciadorCinema = gerenciadorCinema;
    }

    @FXML
    public void initialize(){}
}
