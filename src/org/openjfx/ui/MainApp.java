package org.openjfx.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.openjfx.repository.CinemaRepository;
import org.openjfx.service.GerenciadorCinema;
import org.openjfx.ui.controller.MainController;


public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        CinemaRepository cinemaRepository = new CinemaRepository();
        cinemaRepository.carregarSalas();
        cinemaRepository.carregarFilmes();
        cinemaRepository.carregarSessoes();
        cinemaRepository.carregarIngressos();

        GerenciadorCinema gerenciadorCinema = new GerenciadorCinema(cinemaRepository);

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("view/scene.fxml"));

        Parent root = fxmlLoader.load();

        MainController fxmlController = fxmlLoader.getController();

        fxmlController.setGerenciadorCinema(gerenciadorCinema);

        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("styles/styles.css").toExternalForm());

        stage.setTitle("Gerenciador de Cinema");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}