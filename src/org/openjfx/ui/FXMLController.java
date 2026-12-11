package org.openjfx.ui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import org.openjfx.model.Filme;
import org.openjfx.service.GerenciadorCinema;
import java.io.IOException;
import javafx.scene.control.ButtonType;
import java.util.Optional;


public class FXMLController {

    private GerenciadorCinema gerenciadorCinema;



    @FXML
    private Label labelTitulo;

    @FXML
    private Label labelDescricao;

    @FXML
    private VBox painelInicio;
    @FXML
    private VBox painelFilmes;

    @FXML
    private VBox formularioFilme;
    @FXML
    private Label tituloFormulario;

    private Filme filmeEmEdicao;

    @FXML
    private TextField campoTitulo;

    @FXML
    private TextField campoGenero;

    @FXML
    private TextField campoDuracao;

    @FXML
    private TextField campoClassificacao;

    @FXML
    private TextArea campoSinopse;

    @FXML
    private TableView<Filme> tabelaFilmes;
    @FXML
    private TableColumn<Filme, Integer> colId;
    @FXML
    private TableColumn<Filme, String> colTitulo;
    @FXML
    private TableColumn<Filme, String> colGenero;
    @FXML
    private TableColumn<Filme, Integer> colDuracao;
    @FXML
    private TableColumn<Filme, Integer> colClassificacao;
    @FXML
    private TableColumn<Filme, String > colSinopse;


    public void setGerenciadorCinema(GerenciadorCinema gerenciadorCinema) {
        this.gerenciadorCinema = gerenciadorCinema;
        carregarTabelaFilmes();
    }

    private void carregarTabelaFilmes() {
        tabelaFilmes.getItems().setAll(
                gerenciadorCinema.consultarFilmes()
        );
    }
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colGenero.setCellValueFactory(new PropertyValueFactory<>("genero"));
        colDuracao.setCellValueFactory(new PropertyValueFactory<>("duracaoMinutos"));
        colClassificacao.setCellValueFactory(new PropertyValueFactory<>("classificacaoIndicativa"));
        colSinopse.setCellValueFactory(new PropertyValueFactory<>("sinopse"));
    }

    @FXML
    private void abrirFilmes() {

        painelInicio.setVisible(false);
        painelInicio.setManaged(false);

        painelFilmes.setVisible(true);
        painelFilmes.setManaged(true);
        carregarTabelaFilmes();
    }


    @FXML
    private void mostrarFormularioFilme() {

        formularioFilme.setVisible(true);
        formularioFilme.setManaged(true);
    }


    @FXML
    private void cancelarCadastroFilme() {

        formularioFilme.setVisible(false);
        formularioFilme.setManaged(false);

        limparFormularioFilme();
    }


    @FXML
    private void salvarFilme() {

        String titulo = campoTitulo.getText().trim();
        String genero = campoGenero.getText().trim();
        String sinopse = campoSinopse.getText().trim();

        if (titulo.isEmpty() || genero.isEmpty() || sinopse.isEmpty() || campoDuracao.getText().isBlank()
                || campoClassificacao.getText().isBlank()) {
            exibirAlerta("Preencha todos os campos!");
            return;
        }

        try {
            int duracao = Integer.parseInt(campoDuracao.getText());
            int classificacao = Integer.parseInt(
                    campoClassificacao.getText()
            );

            if (duracao <= 0 || classificacao < 0) {
                exibirAlerta("Informe valores numéricos válidos!");
                return;
            }
            if (filmeEmEdicao == null) {

                // Cadastro de um novo filme
                gerenciadorCinema.cadastraFilme(
                        titulo, genero, duracao, classificacao, sinopse
                );

                exibirAlerta("Filme cadastrado com sucesso!");
            } else {

                filmeEmEdicao.setTitulo(titulo);
                filmeEmEdicao.setGenero(genero);
                filmeEmEdicao.setDuracao(duracao);
                filmeEmEdicao.setClassificacaoIndicativa(classificacao);
                filmeEmEdicao.setSinopse(sinopse);

                gerenciadorCinema.atualizarFilme(filmeEmEdicao);
                exibirAlerta("Filme atualizado com sucesso!");
            }
            filmeEmEdicao = null;

            tituloFormulario.setText("Cadastrar Filme");

            carregarTabelaFilmes();
            limparFormularioFilme();

            formularioFilme.setVisible(false);
            formularioFilme.setManaged(false);

        } catch (NumberFormatException e) {
            exibirAlerta("Duração e classificação devem ser números inteiros!");
        } catch (IOException e) {
            exibirAlerta("Erro ao salvar o filme: " + e.getMessage());
        }
    }



    @FXML
    private void editarFilme() {

        Filme filmeSelecionado = tabelaFilmes.getSelectionModel().getSelectedItem();

        if (filmeSelecionado == null) {
            exibirAlerta("Selecione um filme para editar!");
            return;
        }

        filmeEmEdicao = filmeSelecionado;
        campoTitulo.setText(filmeSelecionado.getTitulo());
        campoGenero.setText(filmeSelecionado.getGenero());
        campoDuracao.setText(String.valueOf(filmeSelecionado.getDuracaoMinutos()));
        campoClassificacao.setText(String.valueOf(filmeSelecionado.getClassificacaoIndicativa()));
        campoSinopse.setText(filmeSelecionado.getSinopse());

        tituloFormulario.setText("Editar Filme");

        formularioFilme.setVisible(true);
        formularioFilme.setManaged(true);
    }


    @FXML
    private void removerFilme() {

        Filme filmeSelecionado =
                tabelaFilmes.getSelectionModel().getSelectedItem();

        if (filmeSelecionado == null) {
            exibirAlerta("Selecione um filme para remover!");
            return;
        }

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);

        confirmacao.setTitle("Remover Filme");
        confirmacao.setHeaderText("Deseja realmente remover este filme?");
        confirmacao.setContentText(
                "Filme: " + filmeSelecionado.getTitulo()
        );

        Optional<ButtonType> resultado = confirmacao.showAndWait();

        if (resultado.isPresent()
                && resultado.get() == ButtonType.OK) {

            try {

                gerenciadorCinema.removeFilme(filmeSelecionado);

                carregarTabelaFilmes();

                exibirAlerta("Filme removido com sucesso!");

            } catch (IOException e) {

                exibirAlerta(e.getMessage());
            }
        }
    }



    @FXML
    private void abrirSessoes() {
        mostrarInicio(
                "Gerenciamento de Sessões",
                "Cadastre e consulte as sessões disponíveis."
        );
    }

    @FXML
    private void abrirIngressos() {
        mostrarInicio(
                "Gerenciamento de Ingressos",
                "Realize compras e cancelamentos de ingressos."
        );
    }

    @FXML
    private void abrirRelatorios() {
        mostrarInicio(
                "Relatórios",
                "Consulte o relatório de vendas por sessão."
        );

    }

    private void mostrarInicio(String titulo, String descricao) {

        painelFilmes.setVisible(false);
        painelFilmes.setManaged(false);

        painelInicio.setVisible(true);
        painelInicio.setManaged(true);

        labelTitulo.setText(titulo);
        labelDescricao.setText(descricao);
    }

    private void limparFormularioFilme() {

        campoTitulo.clear();
        campoGenero.clear();
        campoDuracao.clear();
        campoClassificacao.clear();
        campoSinopse.clear();
    }

    private void exibirAlerta(String mensagem) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle("Gerenciador de Cinema");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);

        alerta.showAndWait();
    }


}

