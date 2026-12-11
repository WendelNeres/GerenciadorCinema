package org.openjfx.ui.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import javafx.scene.layout.VBox;
import org.openjfx.model.RelatorioSessao;
import org.openjfx.model.Sessao;
import org.openjfx.service.GerenciadorCinema;

import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class RelatoriosController {

    private GerenciadorCinema gerenciadorCinema;

    @FXML private ComboBox<Sessao> comboSessoes;

    @FXML private VBox areaRelatorio;

    @FXML private Label lblFilme;
    @FXML private Label lblIdSessao;
    @FXML private Label lblSala;
    @FXML private Label lblDataHora;
    @FXML private Label lblVendidos;
    @FXML private Label lblCancelados;
    @FXML private Label lblFaturamento;

    public void setGerenciadorCinema(GerenciadorCinema gerenciadorCinema) {
        this.gerenciadorCinema = gerenciadorCinema;

        comboSessoes.getItems().setAll(
                gerenciadorCinema.consultarSessoes()
        );
    }

    @FXML
    private void gerarRelatorio() {

        Sessao sessaoSelecionada = comboSessoes.getValue();

        if (sessaoSelecionada == null) {
            exibirAlerta("Selecione uma sessão.");
            return;
        }

        try {

            RelatorioSessao relatorio =
                    gerenciadorCinema.geraRelatorio(sessaoSelecionada.getId());

            preencherRelatorio(relatorio);

            areaRelatorio.setVisible(true);
            areaRelatorio.setManaged(true);

        } catch (IOException e) {
            exibirAlerta(e.getMessage());
        }
    }

    private void preencherRelatorio(RelatorioSessao relatorio) {

        Sessao sessao = relatorio.getSessao();

        lblFilme.setText(sessao.getFilme().getTitulo());

        lblIdSessao.setText(String.valueOf(sessao.getId()));

        lblSala.setText(
                String.valueOf(sessao.getSalaProjecao().getNumeroDaSala())
        );

        lblDataHora.setText(
                sessao.getDataHoraSessao().format(
                        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
                )
        );

        lblVendidos.setText(
                String.valueOf(relatorio.getIngressosVendidos())
        );

        lblCancelados.setText(
                String.valueOf(relatorio.getIngressosCancelados())
        );

        lblFaturamento.setText(
                String.format("R$ %.2f", relatorio.getFaturamentoTotal())
        );
    }

    private void exibirAlerta(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Gerenciador de Cinema");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}
