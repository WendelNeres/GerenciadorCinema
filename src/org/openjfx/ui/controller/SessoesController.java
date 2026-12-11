
package org.openjfx.ui.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;


import org.openjfx.model.Filme;
import org.openjfx.model.Sala;
import org.openjfx.model.Sessao;
import org.openjfx.service.GerenciadorCinema;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class SessoesController {

    private GerenciadorCinema gerenciadorCinema;
    @FXML
    private VBox formularioSessao;
    @FXML
    private ComboBox<Filme> campoFilmes;
    @FXML
    private ComboBox<Sala> campoSalas;
    @FXML
    private DatePicker campoData;
    @FXML
    private TextField campoHorario;
    @FXML
    private TextField campoPreco;
    @FXML
    private TableView<Sessao> tabelaSessoes;
    @FXML
    private TableColumn<Sessao, Integer> colId;
    @FXML
    private TableColumn<Sessao, String> colFilme;
    @FXML
    private TableColumn<Sessao, String> colSala;
    @FXML
    private TableColumn<Sessao, String> colDataHora;
    @FXML
    private TableColumn<Sessao, String> colPreco;
    @FXML
    public void initialize() {

        colId.setCellValueFactory(
                new PropertyValueFactory<>("id")
        );

        colFilme.setCellValueFactory(cell -> new SimpleStringProperty(
                cell.getValue().getFilme().getTitulo()));

        colSala.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        String.valueOf(
                                cell.getValue().getSalaProjecao()
                                        .getNumeroDaSala())));

        colDataHora.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getDataHoraSessao()
                                .format(DateTimeFormatter.ofPattern(
                                        "dd/MM/yyyy HH:mm"
                                ))
                )
        );

        colPreco.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        String.format("R$ %.2f",
                                cell.getValue().getPrecoIngresso())
                )
        );

    }


    public void setGerenciadorCinema(GerenciadorCinema gerenciadorCinema) {
        this.gerenciadorCinema = gerenciadorCinema;
        campoFilmes.getItems().setAll(gerenciadorCinema.consultarFilmes());
        campoSalas.getItems().setAll(gerenciadorCinema.consultaSalas());

        carregarTabelaSessoes();
    }


    private void carregarTabelaSessoes() {

        tabelaSessoes.getItems().setAll(
                gerenciadorCinema.consultarSessoes()
        );
    }


    @FXML
    private void mostrarFormularioSessao() {

        formularioSessao.setVisible(true);
        formularioSessao.setManaged(true);
    }


    @FXML
    private void cancelarCadastroSessao() {

        formularioSessao.setVisible(false);
        formularioSessao.setManaged(false);

        limparFormulario();
    }


    @FXML
    private void salvarSessao() {

        Filme filmeSelecionado = campoFilmes.getValue();
        Sala salaSelecionada = campoSalas.getValue();

        if (filmeSelecionado == null || salaSelecionada == null
                || campoData.getValue() == null
                || campoHorario.getText().isBlank()
                || campoPreco.getText().isBlank()) {

            exibirAlerta("Preencha todos os campos!");
            return;
        }

        try {
            LocalTime horario = LocalTime.parse(
                    campoHorario.getText().trim()
            );

            LocalDateTime dataHora = LocalDateTime.of(
                    campoData.getValue(),
                    horario
            );

            double preco = Double.parseDouble(
                    campoPreco.getText().trim().replace(",", ".")
            );

            if (preco <= 0) {
                exibirAlerta("Informe um preço válido!");
                return;
            }

            gerenciadorCinema.cadastraSessao(filmeSelecionado.getId(),
                    salaSelecionada.getNumeroDaSala(), dataHora, preco);

            exibirAlerta("Sessão cadastrada com sucesso!");

            carregarTabelaSessoes();
            limparFormulario();

            formularioSessao.setVisible(false);
            formularioSessao.setManaged(false);

        } catch (java.time.format.DateTimeParseException e) {

            exibirAlerta("Informe uma data e horário válidos!");

        } catch (NumberFormatException e) {

            exibirAlerta("Informe um preço numérico válido!");

        } catch (IOException e) {

            exibirAlerta("Erro ao cadastrar sessão: " + e.getMessage());
        }
    }


    private void limparFormulario() {

        campoFilmes.getSelectionModel().clearSelection();
        campoSalas.getSelectionModel().clearSelection();
        campoData.setValue(null);
        campoHorario.clear();
        campoPreco.clear();
    }


    private void exibirAlerta(String mensagem) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle("Gerenciador de Cinema");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);

        alerta.showAndWait();
    }
}
