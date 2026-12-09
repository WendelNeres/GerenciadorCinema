package cinema;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CinemaApp extends JFrame {

    // ==================== PALETA DE CORES (TEMA CINEMA) ====================
    private static final Color BG_DARK = new Color(17, 22, 34);
    private static final Color CARD_BG = new Color(27, 34, 50);
    private static final Color INPUT_BG = new Color(36, 45, 66);
    private static final Color BORDER_COLOR = new Color(53, 66, 94);
    private static final Color TEXT_PRIMARY = new Color(241, 245, 249);
    private static final Color TEXT_MUTED = new Color(148, 163, 184);
    private static final Color ACCENT_GOLD = new Color(245, 166, 35);
    private static final Color ACCENT_BLUE = new Color(59, 130, 246);
    private static final Color ACCENT_GREEN = new Color(16, 185, 129);
    private static final Color ACCENT_RED = new Color(239, 68, 68);

    private static final Font FONT_TITLE = new Font("SansSerif", Font.BOLD, 20);
    private static final Font FONT_SUBTITLE = new Font("SansSerif", Font.BOLD, 14);
    private static final Font FONT_BODY = new Font("SansSerif", Font.PLAIN, 13);
    private static final Font FONT_BOLD = new Font("SansSerif", Font.BOLD, 13);

    // Salas IMUTÁVEIS definidas na inicialização
    private final List<Sala> salas = Collections.unmodifiableList(Arrays.asList(
            new Sala(1, 20),
            new Sala(2, 30),
            new Sala(3, 15)
    ));

    // Coleções genéricas nativas do Java
    private final List<Filme> filmes = new ArrayList<>();
    private final List<Sessao> sessoes = new ArrayList<>();

    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private boolean atualizandoCombos = false;

    // Estrutura de tela única
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel painelConteudo = new JPanel(cardLayout);
    private JLabel lblModuloAtual;

    // --- Componentes: Filmes ---
    private JTextField txtTitulo, txtDuracao;
    private JComboBox<String> cbGenero, cbClassificacao;
    private JTextArea txtSinopse;
    private DefaultTableModel modelFilmes;
    private JTable tabelaFilmes;

    // --- Componentes: Sessões ---
    private JComboBox<Sala> cbSalaSessao;
    private JComboBox<Filme> cbFilmeSessao;
    private JTextField txtDataSessao, txtHoraSessao, txtPrecoSessao;
    private DefaultTableModel modelSessoes;

    // --- Componentes: Venda ---
    private JComboBox<Sessao> cbSessaoVenda;
    private JComboBox<Integer> cbAssentoVenda;
    private JLabel lblVendaFilme, lblVendaHorario, lblVendaPreco, lblVendaDisponibilidade;
    private JPanel painelMapaAssentos;
    private final List<JButton> botoesAssentos = new ArrayList<>();

    // --- Componentes: Cancelamento ---
    private JComboBox<Sessao> cbSessaoCancelamento;
    private JComboBox<Ingresso> cbIngressoCancelamento;
    private JPanel cardStatusPrazo;
    private JLabel lblStatusPrazo;

    // --- Componentes: Relatório ---
    private DefaultTableModel modelRelatorio;
    private JLabel lblKpiSessoes, lblKpiVendidos, lblKpiOcupacao, lblKpiTotal;

    public CinemaApp() {
        try {
            // Garante que cores customizadas funcionem igual em Windows, Mac e Linux
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}

        setTitle("CineSys — Sistema de Gerenciamento de Cinema");
        setSize(1060, 700);
        setMinimumSize(new Dimension(940, 620));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_DARK);
        setLayout(new BorderLayout());

        inicializarDadosExemplo();
        criarBarraMenuDropdown();

        add(criarCabecalho(), BorderLayout.NORTH);

        painelConteudo.setBackground(BG_DARK);
        painelConteudo.setBorder(new EmptyBorder(12, 18, 18, 18));
        montarPaineis();
        add(painelConteudo, BorderLayout.CENTER);

        atualizarTodosComponentes();
        navegarPara("VENDER", "Bilheteria  >  Venda de Ingressos");
    }

    private void inicializarDadosExemplo() {
        Filme f1 = new Filme("Interestelar", "Ficção Científica", 169, "10 anos",
                "Uma equipe de exploradores viaja através de um buraco de minhoca no espaço na tentativa de garantir a sobrevivência da humanidade.");
        Filme f2 = new Filme("O Auto da Compadecida 2", "Comédia", 115, "12 anos",
                "As novas aventuras e trapalhadas de João Grilo e Chicó na cidade de Taperoá.");
        filmes.add(f1);
        filmes.add(f2);

        Sessao s1 = new Sessao(f1, salas.get(0), LocalDateTime.now().plusHours(5), 32.00);
        s1.venderIngresso(1);
        s1.venderIngresso(2);
        s1.venderIngresso(7);
        s1.venderIngresso(8);

        Sessao s2 = new Sessao(f2, salas.get(1), LocalDateTime.now().plusHours(1), 28.00);
        s2.venderIngresso(5);
        s2.venderIngresso(14);

        sessoes.add(s1);
        sessoes.add(s2);
    }

    // ==================== MENU DROPDOWN E CABEÇALHO ====================
    private void criarBarraMenuDropdown() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(CARD_BG);
        menuBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR));
        menuBar.setPreferredSize(new Dimension(0, 34));

        JMenu menuCadastros = criarMenuEstilizado("  Cadastros  ");
        JMenuItem itemFilmes = criarMenuItemEstilizado("Gerenciar Filmes");
        JMenuItem itemSessoes = criarMenuItemEstilizado("Gerenciar Sessões");

        itemFilmes.addActionListener(e -> {
            atualizarTabelaFilmes();
            navegarPara("FILMES", "Cadastros  >  Gerenciar Filmes");
        });
        itemSessoes.addActionListener(e -> {
            atualizarCombosSessoes();
            atualizarTabelaSessoes();
            navegarPara("SESSOES", "Cadastros  >  Gerenciar Sessões");
        });
        menuCadastros.add(itemFilmes);
        menuCadastros.add(itemSessoes);

        JMenu menuBilheteria = criarMenuEstilizado("  Bilheteria  ");
        JMenuItem itemVender = criarMenuItemEstilizado("Vender Ingresso");
        JMenuItem itemCancelar = criarMenuItemEstilizado("Cancelar Ingresso");

        itemVender.addActionListener(e -> {
            atualizarTelaVenda();
            navegarPara("VENDER", "Bilheteria  >  Venda de Ingressos");
        });
        itemCancelar.addActionListener(e -> {
            atualizarTelaCancelamento();
            navegarPara("CANCELAR", "Bilheteria  >  Cancelamento de Ingressos");
        });
        menuBilheteria.add(itemVender);
        menuBilheteria.add(itemCancelar);

        JMenu menuRelatorios = criarMenuEstilizado("  Relatórios  ");
        JMenuItem itemRelatorioVendas = criarMenuItemEstilizado("Vendas por Sessão");
        itemRelatorioVendas.addActionListener(e -> {
            atualizarRelatorio();
            navegarPara("RELATORIO", "Relatórios  >  Vendas por Sessão");
        });
        menuRelatorios.add(itemRelatorioVendas);

        menuBar.add(menuCadastros);
        menuBar.add(menuBilheteria);
        menuBar.add(menuRelatorios);
        setJMenuBar(menuBar);
    }

    private JPanel criarCabecalho() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_DARK);
        header.setBorder(new EmptyBorder(14, 20, 4, 20));

        JPanel esquerda = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        esquerda.setOpaque(false);

        JLabel badgeLogo = new JLabel(" CINESYS ");
        badgeLogo.setOpaque(true);
        badgeLogo.setBackground(ACCENT_GOLD);
        badgeLogo.setForeground(new Color(17, 22, 34));
        badgeLogo.setFont(new Font("SansSerif", Font.BOLD, 16));
        badgeLogo.setBorder(new EmptyBorder(4, 8, 4, 8));

        JLabel subtitulo = new JLabel("Gestão de Sessões, Salas e Bilheteria");
        subtitulo.setForeground(TEXT_MUTED);
        subtitulo.setFont(FONT_BODY);

        esquerda.add(badgeLogo);
        esquerda.add(subtitulo);

        lblModuloAtual = new JLabel("", SwingConstants.RIGHT);
        lblModuloAtual.setForeground(ACCENT_GOLD);
        lblModuloAtual.setFont(FONT_BOLD);

        header.add(esquerda, BorderLayout.WEST);
        header.add(lblModuloAtual, BorderLayout.EAST);
        return header;
    }

    private void navegarPara(String card, String caminho) {
        lblModuloAtual.setText(caminho);
        cardLayout.show(painelConteudo, card);
    }

    private void montarPaineis() {
        painelConteudo.add(criarPainelFilmes(), "FILMES");
        painelConteudo.add(criarPainelSessoes(), "SESSOES");
        painelConteudo.add(criarPainelVenda(), "VENDER");
        painelConteudo.add(criarPainelCancelamento(), "CANCELAR");
        painelConteudo.add(criarPainelRelatorio(), "RELATORIO");
    }

    // ==================== 1. PAINEL DE FILMES ====================
    private JPanel criarPainelFilmes() {
        JPanel container = new JPanel(new BorderLayout(16, 0));
        container.setOpaque(false);

        // Card Esquerdo: Formulário
        RoundedPanel cardForm = new RoundedPanel(16, CARD_BG);
        cardForm.setLayout(new BorderLayout(10, 12));
        cardForm.setPreferredSize(new Dimension(370, 0));
        cardForm.setBorder(new EmptyBorder(18, 18, 18, 18));

        cardForm.add(criarTituloCard("Dados do Filme"), BorderLayout.NORTH);

        JPanel campos = new JPanel();
        campos.setLayout(new BoxLayout(campos, BoxLayout.Y_AXIS));
        campos.setOpaque(false);

        txtTitulo = criarTextField();
        cbGenero = criarComboBox(new String[]{"Ação", "Comédia", "Drama", "Ficção Científica", "Terror", "Animação", "Romance"});
        txtDuracao = criarTextField();
        cbClassificacao = criarComboBox(new String[]{"Livre", "10 anos", "12 anos", "14 anos", "16 anos", "18 anos"});
        txtSinopse = new JTextArea(4, 20);
        txtSinopse.setLineWrap(true);
        txtSinopse.setWrapStyleWord(true);
        txtSinopse.setBackground(INPUT_BG);
        txtSinopse.setForeground(TEXT_PRIMARY);
        txtSinopse.setCaretColor(ACCENT_GOLD);
        txtSinopse.setFont(FONT_BODY);
        txtSinopse.setBorder(new EmptyBorder(8, 10, 8, 10));

        JScrollPane scrollSinopse = new JScrollPane(txtSinopse);
        scrollSinopse.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        scrollSinopse.setAlignmentX(Component.LEFT_ALIGNMENT);

        adicionarCampoVertical(campos, "Título do Filme", txtTitulo);
        adicionarCampoVertical(campos, "Gênero (Dropdown)", cbGenero);
        adicionarCampoVertical(campos, "Duração (minutos)", txtDuracao);
        adicionarCampoVertical(campos, "Classificação Indicativa (Dropdown)", cbClassificacao);
        adicionarCampoVertical(campos, "Sinopse", scrollSinopse);

        cardForm.add(campos, BorderLayout.CENTER);

        JPanel gridBotoes = new JPanel(new GridLayout(2, 2, 8, 8));
        gridBotoes.setOpaque(false);
        JButton btnCadastrar = criarBotao("Cadastrar", ACCENT_GREEN, Color.WHITE);
        JButton btnAlterar = criarBotao("Alterar", ACCENT_GOLD, BG_DARK);
        JButton btnExcluir = criarBotao("Excluir", ACCENT_RED, Color.WHITE);
        JButton btnLimpar = criarBotao("Limpar", INPUT_BG, TEXT_PRIMARY);

        btnCadastrar.addActionListener(e -> cadastrarFilme());
        btnAlterar.addActionListener(e -> alterarFilme());
        btnExcluir.addActionListener(e -> excluirFilme());
        btnLimpar.addActionListener(e -> limparCamposFilme());

        gridBotoes.add(btnCadastrar);
        gridBotoes.add(btnAlterar);
        gridBotoes.add(btnExcluir);
        gridBotoes.add(btnLimpar);
        cardForm.add(gridBotoes, BorderLayout.SOUTH);

        // Card Direito: Tabela
        RoundedPanel cardTabela = new RoundedPanel(16, CARD_BG);
        cardTabela.setLayout(new BorderLayout(10, 12));
        cardTabela.setBorder(new EmptyBorder(18, 18, 18, 18));
        cardTabela.add(criarTituloCard("Filmes em Cartaz (clique em uma linha para editar)"), BorderLayout.NORTH);

        modelFilmes = new DefaultTableModel(new String[]{"Título", "Gênero", "Duração", "Classificação", "Sinopse"}, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        tabelaFilmes = criarTabelaEstilizada(modelFilmes);
        tabelaFilmes.getSelectionModel().addListSelectionListener(e -> preencherCamposFilmeSelecionado());

        cardTabela.add(criarScrollTabela(tabelaFilmes), BorderLayout.CENTER);

        container.add(cardForm, BorderLayout.WEST);
        container.add(cardTabela, BorderLayout.CENTER);
        return container;
    }

    private void cadastrarFilme() {
        try {
            String titulo = txtTitulo.getText().trim();
            String genero = (String) cbGenero.getSelectedItem();
            int duracao = Integer.parseInt(txtDuracao.getText().trim());
            String classificacao = (String) cbClassificacao.getSelectedItem();
            String sinopse = txtSinopse.getText().trim();

            if (titulo.isEmpty() || sinopse.isEmpty() || duracao <= 0) {
                mostrarAviso("Preencha todos os campos corretamente!");
                return;
            }
            filmes.add(new Filme(titulo, genero, duracao, classificacao, sinopse));
            limparCamposFilme();
            atualizarTodosComponentes();
            mostrarSucesso("Filme cadastrado com sucesso!");
        } catch (NumberFormatException ex) {
            mostrarAviso("Informe uma duração numérica válida em minutos.");
        }
    }

    private void alterarFilme() {
        int linha = tabelaFilmes.getSelectedRow();
        if (linha < 0) {
            mostrarAviso("Selecione um filme na tabela ao lado para alterar.");
            return;
        }
        try {
            Filme f = filmes.get(linha);
            f.setTitulo(txtTitulo.getText().trim());
            f.setGenero((String) cbGenero.getSelectedItem());
            f.setDuracaoMinutos(Integer.parseInt(txtDuracao.getText().trim()));
            f.setClassificacaoIndicativa((String) cbClassificacao.getSelectedItem());
            f.setSinopse(txtSinopse.getText().trim());
            atualizarTodosComponentes();
            mostrarSucesso("Filme atualizado com sucesso!");
        } catch (NumberFormatException ex) {
            mostrarAviso("Informe uma duração válida.");
        }
    }

    private void excluirFilme() {
        int linha = tabelaFilmes.getSelectedRow();
        if (linha < 0) {
            mostrarAviso("Selecione um filme na tabela ao lado para excluir.");
            return;
        }
        Filme f = filmes.get(linha);
        for (Sessao s : sessoes) {
            if (s.getFilme().equals(f)) {
                mostrarErro("Não é possível excluir: existem sessões vinculadas a este filme.");
                return;
            }
        }
        filmes.remove(linha);
        limparCamposFilme();
        atualizarTodosComponentes();
        mostrarSucesso("Filme excluído com sucesso!");
    }

    private void preencherCamposFilmeSelecionado() {
        int linha = tabelaFilmes.getSelectedRow();
        if (linha >= 0 && linha < filmes.size()) {
            Filme f = filmes.get(linha);
            txtTitulo.setText(f.getTitulo());
            cbGenero.setSelectedItem(f.getGenero());
            txtDuracao.setText(String.valueOf(f.getDuracaoMinutos()));
            cbClassificacao.setSelectedItem(f.getClassificacaoIndicativa());
            txtSinopse.setText(f.getSinopse());
        }
    }

    private void limparCamposFilme() {
        txtTitulo.setText("");
        txtDuracao.setText("");
        txtSinopse.setText("");
        tabelaFilmes.clearSelection();
    }

    // ==================== 2. PAINEL DE SESSÕES ====================
    private JPanel criarPainelSessoes() {
        JPanel container = new JPanel(new BorderLayout(16, 0));
        container.setOpaque(false);

        RoundedPanel cardForm = new RoundedPanel(16, CARD_BG);
        cardForm.setLayout(new BorderLayout(10, 12));
        cardForm.setPreferredSize(new Dimension(370, 0));
        cardForm.setBorder(new EmptyBorder(18, 18, 18, 18));
        cardForm.add(criarTituloCard("Nova Sessão"), BorderLayout.NORTH);

        JPanel campos = new JPanel();
        campos.setLayout(new BoxLayout(campos, BoxLayout.Y_AXIS));
        campos.setOpaque(false);

        cbSalaSessao = criarComboBox(new Sala[0]);
        cbFilmeSessao = criarComboBox(new Filme[0]);
        txtDataSessao = criarTextField();
        txtDataSessao.setText(LocalDateTime.now().plusDays(1).format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        txtHoraSessao = criarTextField();
        txtHoraSessao.setText("20:00");
        txtPrecoSessao = criarTextField();
        txtPrecoSessao.setText("30.00");

        adicionarCampoVertical(campos, "Sala de Projeção (Imutável - Dropdown)", cbSalaSessao);
        adicionarCampoVertical(campos, "Filme em Cartaz (Dropdown)", cbFilmeSessao);
        adicionarCampoVertical(campos, "Data de Exibição (dd/MM/yyyy)", txtDataSessao);
        adicionarCampoVertical(campos, "Horário (HH:mm)", txtHoraSessao);
        adicionarCampoVertical(campos, "Preço do Ingresso (R$)", txtPrecoSessao);

        JLabel notaSala = new JLabel("<html><i>Obs.: As salas são imutáveis e definidas na inicialização.</i></html>");
        notaSala.setForeground(TEXT_MUTED);
        notaSala.setFont(new Font("SansSerif", Font.PLAIN, 11));
        notaSala.setAlignmentX(Component.LEFT_ALIGNMENT);
        campos.add(Box.createVerticalStrut(6));
        campos.add(notaSala);

        cardForm.add(campos, BorderLayout.CENTER);

        JButton btnCadastrar = criarBotao("Cadastrar Sessão", ACCENT_BLUE, Color.WHITE);
        btnCadastrar.setPreferredSize(new Dimension(0, 42));
        btnCadastrar.addActionListener(e -> cadastrarSessao());
        cardForm.add(btnCadastrar, BorderLayout.SOUTH);

        RoundedPanel cardTabela = new RoundedPanel(16, CARD_BG);
        cardTabela.setLayout(new BorderLayout(10, 12));
        cardTabela.setBorder(new EmptyBorder(18, 18, 18, 18));
        cardTabela.add(criarTituloCard("Sessões Programadas"), BorderLayout.NORTH);

        modelSessoes = new DefaultTableModel(new String[]{"ID", "Filme", "Sala", "Data/Hora", "Preço", "Disponíveis"}, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        JTable tabelaSessoes = criarTabelaEstilizada(modelSessoes);
        cardTabela.add(criarScrollTabela(tabelaSessoes), BorderLayout.CENTER);

        container.add(cardForm, BorderLayout.WEST);
        container.add(cardTabela, BorderLayout.CENTER);
        return container;
    }

    private void cadastrarSessao() {
        try {
            Sala sala = (Sala) cbSalaSessao.getSelectedItem();
            Filme filme = (Filme) cbFilmeSessao.getSelectedItem();
            if (sala == null || filme == null) {
                mostrarAviso("Selecione uma sala e um filme.");
                return;
            }
            String dataHoraStr = txtDataSessao.getText().trim() + " " + txtHoraSessao.getText().trim();
            LocalDateTime dataHora = LocalDateTime.parse(dataHoraStr, dtf);
            double preco = Double.parseDouble(txtPrecoSessao.getText().trim().replace(",", "."));
            if (preco <= 0) {
                mostrarAviso("O preço deve ser maior que zero.");
                return;
            }
            sessoes.add(new Sessao(filme, sala, dataHora, preco));
            atualizarTodosComponentes();
            mostrarSucesso("Sessão cadastrada com sucesso!");
        } catch (DateTimeParseException ex) {
            mostrarAviso("Data ou horário inválido! Use dd/MM/yyyy e HH:mm.");
        } catch (NumberFormatException ex) {
            mostrarAviso("Informe um preço numérico válido.");
        }
    }

    // ==================== 3. PAINEL VENDA DE INGRESSOS ====================
    private JPanel criarPainelVenda() {
        JPanel container = new JPanel(new BorderLayout(16, 0));
        container.setOpaque(false);

        // Card Esquerdo: Controles Dropdown e Resumo
        RoundedPanel cardCompra = new RoundedPanel(16, CARD_BG);
        cardCompra.setLayout(new BorderLayout(10, 14));
        cardCompra.setPreferredSize(new Dimension(380, 0));
        cardCompra.setBorder(new EmptyBorder(18, 18, 18, 18));
        cardCompra.add(criarTituloCard("Dados da Compra"), BorderLayout.NORTH);

        JPanel campos = new JPanel();
        campos.setLayout(new BoxLayout(campos, BoxLayout.Y_AXIS));
        campos.setOpaque(false);

        cbSessaoVenda = criarComboBox(new Sessao[0]);
        cbAssentoVenda = criarComboBox(new Integer[0]);

        cbSessaoVenda.addActionListener(e -> {
            if (!atualizandoCombos) atualizarAssentosDisponiveisVenda();
        });
        cbAssentoVenda.addActionListener(e -> {
            if (!atualizandoCombos) atualizarDestaqueMapaAssentos();
        });

        adicionarCampoVertical(campos, "1. Selecione a Sessão (Dropdown)", cbSessaoVenda);
        adicionarCampoVertical(campos, "2. Assento Disponível (Dropdown ou Mapa)", cbAssentoVenda);

        // Card interno de Resumo da Sessão
        RoundedPanel resumoBox = new RoundedPanel(12, INPUT_BG);
        resumoBox.setLayout(new GridLayout(4, 1, 4, 6));
        resumoBox.setBorder(new EmptyBorder(12, 14, 12, 14));
        resumoBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        resumoBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 140));

        lblVendaFilme = criarLabelInfo("Filme: -", TEXT_PRIMARY, true);
        lblVendaHorario = criarLabelInfo("Horário: -", TEXT_MUTED, false);
        lblVendaDisponibilidade = criarLabelInfo("Disponíveis: -", TEXT_MUTED, false);
        lblVendaPreco = criarLabelInfo("Valor do Ingresso: R$ 0,00", ACCENT_GOLD, true);

        resumoBox.add(lblVendaFilme);
        resumoBox.add(lblVendaHorario);
        resumoBox.add(lblVendaDisponibilidade);
        resumoBox.add(lblVendaPreco);

        campos.add(Box.createVerticalStrut(10));
        campos.add(resumoBox);

        cardCompra.add(campos, BorderLayout.CENTER);

        JButton btnVender = criarBotao("Confirmar Compra de Ingresso", ACCENT_GREEN, Color.WHITE);
        btnVender.setPreferredSize(new Dimension(0, 46));
        btnVender.addActionListener(e -> realizarVenda());
        cardCompra.add(btnVender, BorderLayout.SOUTH);

        // Card Direito: Mapa Visual de Assentos
        RoundedPanel cardMapa = new RoundedPanel(16, CARD_BG);
        cardMapa.setLayout(new BorderLayout(10, 14));
        cardMapa.setBorder(new EmptyBorder(18, 18, 18, 18));

        JPanel topoMapa = new JPanel(new BorderLayout(0, 10));
        topoMapa.setOpaque(false);
        topoMapa.add(criarTituloCard("Mapa Interativo de Assentos"), BorderLayout.NORTH);

        RoundedPanel barraTela = new RoundedPanel(10, INPUT_BG);
        barraTela.setLayout(new BorderLayout());
        barraTela.setBorder(BorderFactory.createMatteBorder(3, 0, 0, 0, ACCENT_GOLD));
        barraTela.setPreferredSize(new Dimension(0, 32));
        JLabel lblTela = new JLabel("TELA DE PROJEÇÃO", SwingConstants.CENTER);
        lblTela.setForeground(TEXT_MUTED);
        lblTela.setFont(new Font("SansSerif", Font.BOLD, 12));
        barraTela.add(lblTela, BorderLayout.CENTER);
        topoMapa.add(barraTela, BorderLayout.CENTER);

        cardMapa.add(topoMapa, BorderLayout.NORTH);

        painelMapaAssentos = new JPanel();
        painelMapaAssentos.setOpaque(false);
        JPanel wrapperMapa = new JPanel(new GridBagLayout());
        wrapperMapa.setOpaque(false);
        wrapperMapa.add(painelMapaAssentos);
        cardMapa.add(wrapperMapa, BorderLayout.CENTER);

        // Legenda
        JPanel legenda = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 4));
        legenda.setOpaque(false);
        legenda.add(criarItemLegenda("Disponível", ACCENT_GREEN));
        legenda.add(criarItemLegenda("Selecionado", ACCENT_GOLD));
        legenda.add(criarItemLegenda("Ocupado", ACCENT_RED));
        cardMapa.add(legenda, BorderLayout.SOUTH);

        container.add(cardCompra, BorderLayout.WEST);
        container.add(cardMapa, BorderLayout.CENTER);
        return container;
    }

    private void atualizarAssentosDisponiveisVenda() {
        atualizandoCombos = true;
        cbAssentoVenda.removeAllItems();
        Sessao s = (Sessao) cbSessaoVenda.getSelectedItem();

        painelMapaAssentos.removeAll();
        botoesAssentos.clear();

        if (s != null) {
            List<Integer> disponiveis = s.getAssentosDisponiveis();
            List<Integer> ocupados = s.getAssentosOcupados();

            for (Integer assento : disponiveis) {
                cbAssentoVenda.addItem(assento);
            }

            lblVendaFilme.setText(s.getFilme().getTitulo() + "  (Sala " + s.getSala().getNumero() + ")");
            lblVendaHorario.setText("Exibição: " + s.getDataHora().format(dtf));
            lblVendaDisponibilidade.setText("Assentos livres: " + disponiveis.size() + " de " + s.getSala().getCapacidadeAssentos());
            lblVendaPreco.setText("Valor do Ingresso: R$ " + String.format("%.2f", s.getPrecoIngresso()));

            int cap = s.getSala().getCapacidadeAssentos();
            int colunas = cap <= 15 ? 5 : 6;
            painelMapaAssentos.setLayout(new GridLayout(0, colunas, 10, 10));

            for (int i = 1; i <= cap; i++) {
                final int num = i;
                JButton seatBtn = new JButton(String.format("%02d", num));
                seatBtn.setPreferredSize(new Dimension(54, 42));
                seatBtn.setFont(FONT_BOLD);
                seatBtn.setFocusPainted(false);
                seatBtn.setBorderPainted(false);
                seatBtn.setOpaque(true);

                if (ocupados.contains(num)) {
                    seatBtn.setBackground(ACCENT_RED);
                    seatBtn.setForeground(Color.WHITE);
                    seatBtn.setEnabled(false);
                    seatBtn.setToolTipText("Assento " + num + " (Ocupado)");
                } else {
                    seatBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
                    seatBtn.setToolTipText("Selecionar assento " + num);
                    seatBtn.addActionListener(e -> cbAssentoVenda.setSelectedItem(num));
                }
                botoesAssentos.add(seatBtn);
                painelMapaAssentos.add(seatBtn);
            }
        } else {
            lblVendaFilme.setText("Nenhuma sessão disponível");
        }

        atualizandoCombos = false;
        atualizarDestaqueMapaAssentos();
        painelMapaAssentos.revalidate();
        painelMapaAssentos.repaint();
    }

    private void atualizarDestaqueMapaAssentos() {
        Integer selecionado = (Integer) cbAssentoVenda.getSelectedItem();
        for (JButton btn : botoesAssentos) {
            if (!btn.isEnabled()) continue;
            int num = Integer.parseInt(btn.getText());
            if (selecionado != null && num == selecionado) {
                btn.setBackground(ACCENT_GOLD);
                btn.setForeground(BG_DARK);
            } else {
                btn.setBackground(ACCENT_GREEN);
                btn.setForeground(Color.WHITE);
            }
        }
    }

    private void realizarVenda() {
        Sessao s = (Sessao) cbSessaoVenda.getSelectedItem();
        Integer assento = (Integer) cbAssentoVenda.getSelectedItem();
        if (s == null || assento == null) {
            mostrarAviso("Não há sessão ou assento disponível selecionado.");
            return;
        }
        try {
            Ingresso ing = s.venderIngresso(assento);
            atualizarTodosComponentes();
            mostrarSucesso("Compra confirmada!\n" + ing);
        } catch (Exception ex) {
            mostrarErro(ex.getMessage());
        }
    }

    // ==================== 4. PAINEL CANCELAMENTO ====================
    private JPanel criarPainelCancelamento() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setOpaque(false);

        RoundedPanel card = new RoundedPanel(16, CARD_BG);
        card.setLayout(new BorderLayout(10, 16));
        card.setPreferredSize(new Dimension(580, 420));
        card.setBorder(new EmptyBorder(24, 28, 24, 28));

        card.add(criarTituloCard("Cancelamento de Ingressos (Regra: até 2h antes do início)"), BorderLayout.NORTH);

        JPanel campos = new JPanel();
        campos.setLayout(new BoxLayout(campos, BoxLayout.Y_AXIS));
        campos.setOpaque(false);

        cbSessaoCancelamento = criarComboBox(new Sessao[0]);
        cbIngressoCancelamento = criarComboBox(new Ingresso[0]);

        cbSessaoCancelamento.addActionListener(e -> {
            if (!atualizandoCombos) atualizarIngressosCancelamento();
        });

        adicionarCampoVertical(campos, "1. Selecione a Sessão (Dropdown)", cbSessaoCancelamento);
        adicionarCampoVertical(campos, "2. Selecione o Ingresso Comprado (Dropdown)", cbIngressoCancelamento);

        cardStatusPrazo = new RoundedPanel(12, INPUT_BG);
        cardStatusPrazo.setLayout(new BorderLayout());
        cardStatusPrazo.setBorder(new EmptyBorder(14, 16, 14, 16));
        cardStatusPrazo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 75));
        cardStatusPrazo.setAlignmentX(Component.LEFT_ALIGNMENT);

        lblStatusPrazo = new JLabel("Selecione uma sessão para verificar o prazo...");
        lblStatusPrazo.setFont(FONT_BOLD);
        lblStatusPrazo.setForeground(TEXT_PRIMARY);
        cardStatusPrazo.add(lblStatusPrazo, BorderLayout.CENTER);

        campos.add(Box.createVerticalStrut(12));
        campos.add(cardStatusPrazo);

        card.add(campos, BorderLayout.CENTER);

        JButton btnCancelar = criarBotao("Cancelar Ingresso e Liberar Assento", ACCENT_RED, Color.WHITE);
        btnCancelar.setPreferredSize(new Dimension(0, 46));
        btnCancelar.addActionListener(e -> realizarCancelamento());
        card.add(btnCancelar, BorderLayout.SOUTH);

        wrapper.add(card);
        return wrapper;
    }

    private void atualizarIngressosCancelamento() {
        cbIngressoCancelamento.removeAllItems();
        Sessao s = (Sessao) cbSessaoCancelamento.getSelectedItem();
        if (s != null) {
            for (Ingresso ing : s.getIngressosVendidos()) {
                cbIngressoCancelamento.addItem(ing);
            }
            Duration d = Duration.between(LocalDateTime.now(), s.getDataHora());
            long horas = d.toHours();
            long mins = d.minusHours(horas).toMinutes();

            if (d.isNegative()) {
                cardStatusPrazo.setBackground(new Color(80, 28, 34));
                lblStatusPrazo.setForeground(new Color(254, 202, 202));
                lblStatusPrazo.setText("PRAZO EXPIRADO: A sessão já foi iniciada.");
            } else if (LocalDateTime.now().isAfter(s.getDataHora().minusHours(2))) {
                cardStatusPrazo.setBackground(new Color(80, 28, 34));
                lblStatusPrazo.setForeground(new Color(254, 202, 202));
                lblStatusPrazo.setText("BLOQUEADO: Faltam " + horas + "h " + mins + "min (mínimo exigido: 2h00).");
            } else {
                cardStatusPrazo.setBackground(new Color(18, 66, 52));
                lblStatusPrazo.setForeground(new Color(167, 243, 208));
                lblStatusPrazo.setText("PERMITIDO: Faltam " + horas + "h " + mins + "min para o início da sessão.");
            }
        } else {
            lblStatusPrazo.setText("Nenhuma sessão cadastrada.");
        }
    }

    private void realizarCancelamento() {
        Sessao s = (Sessao) cbSessaoCancelamento.getSelectedItem();
        Ingresso ing = (Ingresso) cbIngressoCancelamento.getSelectedItem();
        if (s == null || ing == null) {
            mostrarAviso("Selecione um ingresso válido para cancelar.");
            return;
        }
        try {
            s.cancelarIngresso(ing);
            atualizarTodosComponentes();
            mostrarSucesso("Ingresso cancelado! O assento " + ing.getNumeroAssento() + " voltou a ficar disponível.");
        } catch (Exception ex) {
            mostrarErro(ex.getMessage());
        }
    }

    // ==================== 5. PAINEL RELATÓRIO ====================
    private JPanel criarPainelRelatorio() {
        JPanel container = new JPanel(new BorderLayout(0, 14));
        container.setOpaque(false);

        // Linha superior com 4 KPI Cards
        JPanel kpis = new JPanel(new GridLayout(1, 4, 14, 0));
        kpis.setOpaque(false);
        kpis.setPreferredSize(new Dimension(0, 95));

        lblKpiSessoes = new JLabel("0");
        lblKpiVendidos = new JLabel("0");
        lblKpiOcupacao = new JLabel("0%");
        lblKpiTotal = new JLabel("R$ 0,00");

        kpis.add(criarCardKpi("SESSÕES ATIVAS", lblKpiSessoes, ACCENT_BLUE));
        kpis.add(criarCardKpi("INGRESSOS VENDIDOS", lblKpiVendidos, ACCENT_GOLD));
        kpis.add(criarCardKpi("OCUPAÇÃO MÉDIA", lblKpiOcupacao, ACCENT_GREEN));
        kpis.add(criarCardKpi("ARRECADAÇÃO TOTAL", lblKpiTotal, new Color(168, 85, 247)));

        container.add(kpis, BorderLayout.NORTH);

        // Tabela de Relatório
        RoundedPanel cardTabela = new RoundedPanel(16, CARD_BG);
        cardTabela.setLayout(new BorderLayout(10, 12));
        cardTabela.setBorder(new EmptyBorder(18, 18, 18, 18));

        JPanel topoRel = new JPanel(new BorderLayout());
        topoRel.setOpaque(false);
        topoRel.add(criarTituloCard("Detalhamento de Vendas por Sessão"), BorderLayout.WEST);
        JButton btnAtualizar = criarBotao("Atualizar Dados", INPUT_BG, TEXT_PRIMARY);
        btnAtualizar.addActionListener(e -> atualizarRelatorio());
        topoRel.add(btnAtualizar, BorderLayout.EAST);

        cardTabela.add(topoRel, BorderLayout.NORTH);

        modelRelatorio = new DefaultTableModel(
                new String[]{"Sessão / Filme / Sala", "Qtd. Vendidos", "Assentos Ocupados", "Valor Arrecadado"}, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        JTable tabelaRelatorio = criarTabelaEstilizada(modelRelatorio);
        cardTabela.add(criarScrollTabela(tabelaRelatorio), BorderLayout.CENTER);

        container.add(cardTabela, BorderLayout.CENTER);
        return container;
    }

    // ==================== ATUALIZAÇÕES DE DADOS ====================
    private void atualizarTodosComponentes() {
        atualizarTabelaFilmes();
        atualizarCombosSessoes();
        atualizarTabelaSessoes();
        atualizarTelaVenda();
        atualizarTelaCancelamento();
        atualizarRelatorio();
    }

    private void atualizarTabelaFilmes() {
        modelFilmes.setRowCount(0);
        for (Filme f : filmes) {
            modelFilmes.addRow(new Object[]{
                    f.getTitulo(), f.getGenero(), f.getDuracaoMinutos() + " min",
                    f.getClassificacaoIndicativa(), f.getSinopse()
            });
        }
    }

    private void atualizarCombosSessoes() {
        atualizandoCombos = true;
        cbSalaSessao.removeAllItems();
        for (Sala s : salas) cbSalaSessao.addItem(s);
        cbFilmeSessao.removeAllItems();
        for (Filme f : filmes) cbFilmeSessao.addItem(f);
        atualizandoCombos = false;
    }

    private void atualizarTabelaSessoes() {
        modelSessoes.setRowCount(0);
        for (Sessao s : sessoes) {
            modelSessoes.addRow(new Object[]{
                    "#" + s.getId(),
                    s.getFilme().getTitulo(),
                    "Sala " + s.getSala().getNumero(),
                    s.getDataHora().format(dtf),
                    String.format("R$ %.2f", s.getPrecoIngresso()),
                    s.getAssentosDisponiveis().size() + " / " + s.getSala().getCapacidadeAssentos()
            });
        }
    }

    private void atualizarTelaVenda() {
        atualizandoCombos = true;
        cbSessaoVenda.removeAllItems();
        for (Sessao s : sessoes) cbSessaoVenda.addItem(s);
        atualizandoCombos = false;
        atualizarAssentosDisponiveisVenda();
    }

    private void atualizarTelaCancelamento() {
        atualizandoCombos = true;
        cbSessaoCancelamento.removeAllItems();
        for (Sessao s : sessoes) cbSessaoCancelamento.addItem(s);
        atualizandoCombos = false;
        atualizarIngressosCancelamento();
    }

    private void atualizarRelatorio() {
        modelRelatorio.setRowCount(0);
        double totalGeral = 0.0;
        int totalVendidos = 0;
        int capacidadeTotal = 0;

        for (Sessao s : sessoes) {
            List<Integer> ocupados = s.getAssentosOcupados();
            int vendidos = s.getIngressosVendidos().size();
            int cap = s.getSala().getCapacidadeAssentos();
            double arrecadado = s.getTotalArrecadado();

            totalVendidos += vendidos;
            capacidadeTotal += cap;
            totalGeral += arrecadado;

            modelRelatorio.addRow(new Object[]{
                    "Sessão #" + s.getId() + " — " + s.getFilme().getTitulo() + " (Sala " + s.getSala().getNumero() + ")",
                    vendidos + " / " + cap,
                    ocupados.isEmpty() ? "Nenhum" : ocupados.toString(),
                    String.format("R$ %.2f", arrecadado)
            });
        }

        double perc = capacidadeTotal == 0 ? 0.0 : (totalVendidos * 100.0) / capacidadeTotal;
        lblKpiSessoes.setText(String.valueOf(sessoes.size()));
        lblKpiVendidos.setText(String.valueOf(totalVendidos));
        lblKpiOcupacao.setText(String.format("%.1f%%", perc));
        lblKpiTotal.setText(String.format("R$ %.2f", totalGeral));
    }

    // ==================== FÁBRICA DE COMPONENTES ESTILIZADOS ====================
    private JMenu criarMenuEstilizado(String texto) {
        JMenu menu = new JMenu(texto);
        menu.setForeground(TEXT_PRIMARY);
        menu.setFont(FONT_BOLD);
        menu.getPopupMenu().setBackground(CARD_BG);
        menu.getPopupMenu().setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        return menu;
    }

    private JMenuItem criarMenuItemEstilizado(String texto) {
        JMenuItem item = new JMenuItem(texto);
        item.setBackground(CARD_BG);
        item.setForeground(TEXT_PRIMARY);
        item.setFont(FONT_BODY);
        item.setBorder(new EmptyBorder(8, 16, 8, 22));
        return item;
    }

    private JLabel criarTituloCard(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setForeground(TEXT_PRIMARY);
        lbl.setFont(FONT_TITLE);
        lbl.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR));
        return lbl;
    }

    private JTextField criarTextField() {
        JTextField tf = new JTextField();
        tf.setBackground(INPUT_BG);
        tf.setForeground(TEXT_PRIMARY);
        tf.setCaretColor(ACCENT_GOLD);
        tf.setFont(FONT_BODY);
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        tf.setPreferredSize(new Dimension(0, 36));
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                new EmptyBorder(4, 10, 4, 10)
        ));
        return tf;
    }

    private <T> JComboBox<T> criarComboBox(T[] itens) {
        JComboBox<T> cb = new JComboBox<>(itens);
        cb.setBackground(INPUT_BG);
        cb.setForeground(TEXT_PRIMARY);
        cb.setFont(FONT_BODY);
        cb.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        cb.setPreferredSize(new Dimension(0, 36));
        cb.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        cb.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                lbl.setBorder(new EmptyBorder(6, 10, 6, 10));
                if (isSelected) {
                    lbl.setBackground(ACCENT_GOLD);
                    lbl.setForeground(BG_DARK);
                } else {
                    lbl.setBackground(INPUT_BG);
                    lbl.setForeground(TEXT_PRIMARY);
                }
                return lbl;
            }
        });
        return cb;
    }

    private void adicionarCampoVertical(JPanel pai, String rotulo, JComponent comp) {
        JLabel lbl = new JLabel(rotulo);
        lbl.setForeground(TEXT_MUTED);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        comp.setAlignmentX(Component.LEFT_ALIGNMENT);
        pai.add(lbl);
        pai.add(Box.createVerticalStrut(4));
        pai.add(comp);
        pai.add(Box.createVerticalStrut(10));
    }

    private JButton criarBotao(String texto, Color bg, Color fg) {
        JButton btn = new JButton(texto);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFont(FONT_BOLD);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 16, 10, 16));
        Color hover = bg.brighter();
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { btn.setBackground(hover); }
            @Override public void mouseExited(MouseEvent e) { btn.setBackground(bg); }
        });
        return btn;
    }

    private JTable criarTabelaEstilizada(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setBackground(CARD_BG);
        table.setForeground(TEXT_PRIMARY);
        table.setGridColor(BORDER_COLOR);
        table.setRowHeight(32);
        table.setFont(FONT_BODY);
        table.setSelectionBackground(new Color(59, 130, 246, 90));
        table.setSelectionForeground(TEXT_PRIMARY);
        table.setShowVerticalLines(false);

        JTableHeader header = table.getTableHeader();
        header.setBackground(INPUT_BG);
        header.setForeground(ACCENT_GOLD);
        header.setFont(FONT_BOLD);
        header.setPreferredSize(new Dimension(0, 36));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR));

        DefaultTableCellRenderer centerPadding = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean sel, boolean foc, int row, int col) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                l.setBorder(new EmptyBorder(0, 10, 0, 10));
                if (!sel) l.setBackground(row % 2 == 0 ? CARD_BG : new Color(32, 40, 58));
                return l;
            }
        };
        table.setDefaultRenderer(Object.class, centerPadding);
        return table;
    }

    private JScrollPane criarScrollTabela(JTable table) {
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(CARD_BG);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        return scroll;
    }

    private RoundedPanel criarCardKpi(String titulo, JLabel lblValor, Color corDestaque) {
        RoundedPanel card = new RoundedPanel(14, CARD_BG);
        card.setLayout(new BorderLayout(0, 6));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, corDestaque),
                new EmptyBorder(14, 16, 14, 16)
        ));
        JLabel lblTit = new JLabel(titulo);
        lblTit.setForeground(TEXT_MUTED);
        lblTit.setFont(new Font("SansSerif", Font.BOLD, 11));

        lblValor.setForeground(TEXT_PRIMARY);
        lblValor.setFont(new Font("SansSerif", Font.BOLD, 22));

        card.add(lblTit, BorderLayout.NORTH);
        card.add(lblValor, BorderLayout.CENTER);
        return card;
    }

    private JPanel criarItemLegenda(String texto, Color cor) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        p.setOpaque(false);
        JPanel quadrado = new JPanel();
        quadrado.setBackground(cor);
        quadrado.setPreferredSize(new Dimension(14, 14));
        JLabel lbl = new JLabel(texto);
        lbl.setForeground(TEXT_MUTED);
        lbl.setFont(FONT_BODY);
        p.add(quadrado);
        p.add(lbl);
        return p;
    }

    private JLabel criarLabelInfo(String texto, Color cor, boolean negrito) {
        JLabel lbl = new JLabel(texto);
        lbl.setForeground(cor);
        lbl.setFont(negrito ? FONT_SUBTITLE : FONT_BODY);
        return lbl;
    }

    private void mostrarSucesso(String msg) { JOptionPane.showMessageDialog(this, msg, "Sucesso", JOptionPane.INFORMATION_MESSAGE); }
    private void mostrarAviso(String msg) { JOptionPane.showMessageDialog(this, msg, "Atenção", JOptionPane.WARNING_MESSAGE); }
    private void mostrarErro(String msg) { JOptionPane.showMessageDialog(this, msg, "Operação Bloqueada", JOptionPane.ERROR_MESSAGE); }

    // Painel customizado com cantos arredondados
    static class RoundedPanel extends JPanel {
        private final int radius;
        private final Color bgColor;

        RoundedPanel(int radius, Color bgColor) {
            this.radius = radius;
            this.bgColor = bgColor;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CinemaApp().setVisible(true));
    }
}