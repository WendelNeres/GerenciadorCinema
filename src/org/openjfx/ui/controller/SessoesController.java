package org.openjfx.ui.controller;

import javafx.fxml.FXML;
import org.openjfx.service.GerenciadorCinema;

public class SessoesController {
    private GerenciadorCinema gerenciadorCinema;

    public void setGerenciadorCinema(GerenciadorCinema gerenciadorCinema) {
        this.gerenciadorCinema = gerenciadorCinema;
    }


    @FXML
    public void initialize(){}
}
