package org.openjfx.ui.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.openjfx.service.GerenciadorCinema;

import java.io.IOException;

public class MainController {
    private GerenciadorCinema gerenciadorCinema;
    @FXML
    private StackPane areaConteudo;

    public void setGerenciadorCinema(GerenciadorCinema gerenciadorCinema) {
        this.gerenciadorCinema = gerenciadorCinema;
    }



    @FXML
    public void abrirFilmes() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/openjfx/ui/view/filmes.fxml")
            );
            Parent tela = loader.load();

            FilmesController controller = loader.getController();
            controller.setGerenciadorCinema(gerenciadorCinema);

            areaConteudo.getChildren().setAll(tela);

        } catch (IOException e) {
            exibirAlerta("Erro ao carregar a tela de filmes: " + e.getMessage());
        }
    }

    @FXML
    public void abrirSessoes() {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/openjfx/ui/view/sessoes.fxml")
            );
            Parent tela = loader.load();

            SessoesController controller = loader.getController();
            controller.setGerenciadorCinema(gerenciadorCinema);

            areaConteudo.getChildren().setAll(tela);

        } catch (IOException e) {
            exibirAlerta("Erro ao carregar a tela de Sessões: " + e.getMessage());
        }
    }

    @FXML
    public void abrirIngressos() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/openjfx/ui/view/ingressos.fxml")
            );
            Parent tela = loader.load();

            IngressosController controller = loader.getController();
            controller.setGerenciadorCinema(gerenciadorCinema);

            areaConteudo.getChildren().setAll(tela);

        } catch (IOException e) {
            exibirAlerta("Erro ao carregar a tela de Sessões: " + e.getMessage());
        }
    }

    @FXML
    public void abrirRelatorios() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/openjfx/ui/view/relatorios.fxml")
            );
            Parent tela = loader.load();

            RelatoriosController controller = loader.getController();
            controller.setGerenciadorCinema(gerenciadorCinema);

            areaConteudo.getChildren().setAll(tela);

        } catch (IOException e) {
            exibirAlerta("Erro ao carregar a tela de Relatorios: " + e.getMessage());
        }
    }

    private void exibirAlerta(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Gerenciador de Cinema");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }

}
