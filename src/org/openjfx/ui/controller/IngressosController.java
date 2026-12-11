package org.openjfx.ui.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import org.openjfx.model.Ingresso;
import org.openjfx.model.Sessao;
import org.openjfx.service.GerenciadorCinema;

import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class IngressosController {

    private GerenciadorCinema gerenciadorCinema;

    @FXML private VBox formularioIngresso;

    @FXML private ComboBox<Sessao> campoSessoes;
    @FXML private TextField campoAssento;

    @FXML private TableView<Ingresso> tabelaIngressos;

    @FXML private TableColumn<Ingresso, String> colFilme;
    @FXML private TableColumn<Ingresso, String> colDataHora;
    @FXML private TableColumn<Ingresso, Integer> colAssento;
    @FXML private TableColumn<Ingresso, String> colValor;
    @FXML private TableColumn<Ingresso, String> colSituacao;

    @FXML
    public void initialize() {

        colFilme.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getSessao().getFilme().getTitulo()
                )
        );

        colDataHora.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getSessao().getDataHoraSessao()
                                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
                )
        );

        colAssento.setCellValueFactory(
                new PropertyValueFactory<>("numeroAssento")
        );

        colValor.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        String.format("R$ %.2f", cell.getValue().getValorPago())
                )
        );

        colSituacao.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().isAtivo() ? "Ativo" : "Cancelado"
                )
        );
    }

    public void setGerenciadorCinema(GerenciadorCinema gerenciadorCinema) {
        this.gerenciadorCinema = gerenciadorCinema;
        campoSessoes.getItems().setAll(gerenciadorCinema.consultarSessoes());
        carregarTabelaIngressos();
    }

    private void carregarTabelaIngressos() {
        tabelaIngressos.getItems().setAll(gerenciadorCinema.consultarIngressos());
    }

    @FXML
    private void mostrarFormularioIngresso() {
        formularioIngresso.setVisible(true);
        formularioIngresso.setManaged(true);
    }

    @FXML
    private void cancelarFormulario() {
        formularioIngresso.setVisible(false);
        formularioIngresso.setManaged(false);

        campoSessoes.getSelectionModel().clearSelection();
        campoAssento.clear();
    }
    @FXML
    private void salvarIngresso() {

        try {
            Sessao sessaoSelecionada = campoSessoes.getValue();

            if (sessaoSelecionada == null) {
                throw new IOException("Selecione uma sessão.");
            }

            if (campoAssento.getText().trim().isEmpty()) {
                throw new IOException("Informe o número do assento.");
            }

            int numeroAssento = Integer.parseInt(campoAssento.getText().trim());

            gerenciadorCinema.compraIngresso(sessaoSelecionada.getId(), numeroAssento);

            carregarTabelaIngressos();
            cancelarFormulario();

            exibirAlerta("Ingresso comprado com sucesso!");

        } catch (NumberFormatException e) {
            exibirAlerta("Informe um número de assento válido.");

        } catch (IOException e) {
            exibirAlerta(e.getMessage());
        }
    }

    @FXML
    private void cancelarIngresso() {

        Ingresso ingressoSelecionado =
                tabelaIngressos.getSelectionModel().getSelectedItem();

        if (ingressoSelecionado == null) {
            exibirAlerta("Selecione um ingresso na tabela.");
            return;
        }

        if (!ingressoSelecionado.isAtivo()) {
            exibirAlerta("Este ingresso já foi cancelado.");
            return;
        }

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Cancelar Ingresso");
        confirmacao.setHeaderText("Deseja realmente cancelar este ingresso?");
        confirmacao.setContentText(
                "Filme: " + ingressoSelecionado.getSessao().getFilme().getTitulo()
                        + "\nAssento: " + ingressoSelecionado.getNumeroAssento()
        );

        if (confirmacao.showAndWait().orElse(ButtonType.CANCEL)
                == ButtonType.OK) {

            try {
                gerenciadorCinema.cancelaIngresso(
                        ingressoSelecionado.getSessao().getId(),
                        ingressoSelecionado.getNumeroAssento()
                );

                carregarTabelaIngressos();

                exibirAlerta("Ingresso cancelado com sucesso!");

            } catch (IOException e) {
                exibirAlerta(e.getMessage());
            }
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
