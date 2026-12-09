package cinema;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.time.*;
import java.time.format.*;
import java.util.*;

/** Interface JavaFX do CineSys. A lógica de domínio permanece nas classes Filme, Sala, Sessao e Ingresso. */
public class CinemaApp extends Application {
    private static final String BG="#111622", CARD="#1b2232", INPUT="#242d42", BORDER="#35425e";
    private static final String TEXT="#f1f5f9", MUTED="#94a3b8", GOLD="#f5a623", BLUE="#3b82f6", GREEN="#10b981", RED="#ef4444";
    private final List<Sala> salas = Collections.unmodifiableList(Arrays.asList(new Sala(1,20),new Sala(2,30),new Sala(3,15)));
    private final List<Filme> filmes = new ArrayList<>();
    private final List<Sessao> sessoes = new ArrayList<>();
    private final DateTimeFormatter dtf=DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private final StackPane conteudo=new StackPane();
    private Label modulo;

    private TextField titulo,duracao,data,hora,preco;
    private ComboBox<String> genero,classificacao;
    private TextArea sinopse;
    private TableView<Filme> tabelaFilmes;
    private TableView<Sessao> tabelaSessoes;
    private ComboBox<Sala> salaSessao;
    private ComboBox<Filme> filmeSessao;
    private ComboBox<Sessao> sessaoVenda,sessaoCancel;
    private ComboBox<Integer> assentoVenda;
    private ComboBox<Ingresso> ingressoCancel;
    private Label vendaFilme,vendaHorario,vendaDisponibilidade,vendaPreco,statusPrazo;
    private FlowPane mapaAssentos;
    private final Map<Integer,Button> botoesAssentos=new HashMap<>();
    private TableView<Sessao> tabelaRelatorio;
    private Label kpiSessoes,kpiVendidos,kpiOcupacao,kpiTotal;

    @Override public void start(Stage stage) {
        inicializarDados();
        BorderPane root=new BorderPane(); root.setStyle("-fx-background-color:"+BG+";");
        MenuBar menu=criarMenu(); root.setTop(new VBox(cabecalho(),menu));
        conteudo.setPadding(new Insets(14,18,18,18)); root.setCenter(conteudo);
        montarTelas(); atualizarTudo(); mostrar("VENDER","Bilheteria  >  Venda de Ingressos");
        Scene scene=new Scene(root,1100,730); stage.setTitle("CineSys — Sistema de Gerenciamento de Cinema"); stage.setMinWidth(940); stage.setMinHeight(620); stage.setScene(scene); stage.show();
    }
    private void inicializarDados(){
        Filme f1=new Filme("Interestelar","Ficção Científica",169,"10 anos","Uma equipe de exploradores viaja através de um buraco de minhoca no espaço na tentativa de garantir a sobrevivência da humanidade.");
        Filme f2=new Filme("O Auto da Compadecida 2","Comédia",115,"12 anos","As novas aventuras e trapalhadas de João Grilo e Chicó na cidade de Taperoá."); filmes.add(f1); filmes.add(f2);
        Sessao s1=new Sessao(f1,salas.get(0),LocalDateTime.now().plusHours(5),32); s1.venderIngresso(1);s1.venderIngresso(2);s1.venderIngresso(7);s1.venderIngresso(8);
        Sessao s2=new Sessao(f2,salas.get(1),LocalDateTime.now().plusHours(1),28);s2.venderIngresso(5);s2.venderIngresso(14);sessoes.add(s1);sessoes.add(s2);
    }
    private HBox cabecalho(){ HBox h=new HBox(12);h.setAlignment(Pos.CENTER_LEFT);h.setPadding(new Insets(16,20,10,20)); Label logo=new Label(" CINESYS ");logo.setStyle("-fx-background-color:"+GOLD+";-fx-text-fill:"+BG+";-fx-font-size:16px;-fx-font-weight:bold;-fx-padding:6 9;"); Label sub=label("Gestão de Sessões, Salas e Bilheteria",MUTED,13,false); Region spacer=new Region();HBox.setHgrow(spacer,Priority.ALWAYS);modulo=label("",GOLD,13,true);h.getChildren().addAll(logo,sub,spacer,modulo);return h; }
    private MenuBar criarMenu(){ MenuBar bar=new MenuBar();bar.setStyle("-fx-background-color:"+CARD+";");
        Menu cad=new Menu("Cadastros");MenuItem mf=new MenuItem("Gerenciar Filmes"),ms=new MenuItem("Gerenciar Sessões");mf.setOnAction(e->mostrar("FILMES","Cadastros  >  Gerenciar Filmes"));ms.setOnAction(e->mostrar("SESSOES","Cadastros  >  Gerenciar Sessões"));cad.getItems().addAll(mf,ms);
        Menu bil=new Menu("Bilheteria");MenuItem mv=new MenuItem("Vender Ingresso"),mc=new MenuItem("Cancelar Ingresso");mv.setOnAction(e->mostrar("VENDER","Bilheteria  >  Venda de Ingressos"));mc.setOnAction(e->mostrar("CANCELAR","Bilheteria  >  Cancelamento de Ingressos"));bil.getItems().addAll(mv,mc);
        Menu rel=new Menu("Relatórios");MenuItem mr=new MenuItem("Vendas por Sessão");mr.setOnAction(e->{atualizarRelatorio();mostrar("RELATORIO","Relatórios  >  Vendas por Sessão");});rel.getItems().add(mr);bar.getMenus().addAll(cad,bil,rel);return bar;
    }
    private void montarTelas(){conteudo.getChildren().addAll(telaFilmes(),telaSessoes(),telaVenda(),telaCancelamento(),telaRelatorio());}
    private void mostrar(String id,String caminho){for(javafx.scene.Node n:conteudo.getChildren())n.setVisible(false);conteudo.getChildren().stream().filter(n->id.equals(n.getUserData())).findFirst().ifPresent(n->n.setVisible(true));modulo.setText(caminho);switch(id){case"FILMES"->atualizarFilmes();case"SESSOES"->atualizarSessoes();case"VENDER"->atualizarVenda();case"CANCELAR"->atualizarCancelamento();case"RELATORIO"->atualizarRelatorio();}}
    private VBox telaFilmes(){
        titulo=field();duracao=field();genero=combo("Ação","Comédia","Drama","Ficção Científica","Terror","Animação","Romance");classificacao=combo("Livre","10 anos","12 anos","14 anos","16 anos","18 anos");sinopse=new TextArea();sinopse.setPrefRowCount(4);sinopse.setWrapText(true);styleInput(sinopse);
        VBox form=card("Dados do Filme",campo("Título do Filme",titulo),campo("Gênero (Dropdown)",genero),campo("Duração (minutos)",duracao),campo("Classificação Indicativa (Dropdown)",classificacao),campo("Sinopse",sinopse));
        Button add=button("Cadastrar",GREEN),edit=button("Alterar",GOLD),del=button("Excluir",RED),clear=button("Limpar",INPUT);add.setOnAction(e->cadastrarFilme());edit.setOnAction(e->alterarFilme());del.setOnAction(e->excluirFilme());clear.setOnAction(e->limparFilme());HBox actions=new HBox(8,add,edit,del,clear);form.getChildren().add(actions);
        tabelaFilmes=table();col(tabelaFilmes,"Título",Filme::getTitulo);col(tabelaFilmes,"Gênero",Filme::getGenero);col(tabelaFilmes,"Duração",f->f.getDuracaoMinutos()+" min");col(tabelaFilmes,"Classificação",Filme::getClassificacaoIndicativa);col(tabelaFilmes,"Sinopse",Filme::getSinopse);tabelaFilmes.getSelectionModel().selectedItemProperty().addListener((o,a,f)->{if(f!=null){titulo.setText(f.getTitulo());genero.setValue(f.getGenero());duracao.setText(""+f.getDuracaoMinutos());classificacao.setValue(f.getClassificacaoIndicativa());sinopse.setText(f.getSinopse());}});
        VBox list=card("Filmes em Cartaz (clique em uma linha para editar)",tabelaFilmes);HBox row=new HBox(14,form,list);HBox.setHgrow(list,Priority.ALWAYS);form.setPrefWidth(350);return page(row,"FILMES");
    }
    private VBox telaSessoes(){salaSessao=new ComboBox<>();salaSessao.getItems().setAll(salas);filmeSessao=new ComboBox<>();data=field();data.setText(LocalDate.now().plusDays(1).format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));hora=field();hora.setText("20:00");preco=field();preco.setText("30.00");Button add=button("Cadastrar Sessão",BLUE);add.setOnAction(e->cadastrarSessao());
        VBox form=card("Nova Sessão",campo("Sala de Projeção (Imutável - Dropdown)",salaSessao),campo("Filme em Cartaz (Dropdown)",filmeSessao),campo("Data de Exibição (dd/MM/yyyy)",data),campo("Horário (HH:mm)",hora),campo("Preço do Ingresso (R$)",preco),label("Obs.: As salas são imutáveis e definidas na inicialização.",MUTED,11,false),add);form.setPrefWidth(350);
        tabelaSessoes=table();col(tabelaSessoes,"ID",s->"#"+s.getId());col(tabelaSessoes,"Filme",s->s.getFilme().getTitulo());col(tabelaSessoes,"Sala",s->"Sala "+s.getSala().getNumero());col(tabelaSessoes,"Data/Hora",s->s.getDataHora().format(dtf));col(tabelaSessoes,"Preço",s->String.format("R$ %.2f",s.getPrecoIngresso()));col(tabelaSessoes,"Disponíveis",s->s.getAssentosDisponiveis().size()+" / "+s.getSala().getCapacidadeAssentos());VBox list=card("Sessões Programadas",tabelaSessoes);HBox row=new HBox(14,form,list);HBox.setHgrow(list,Priority.ALWAYS);return page(row,"SESSOES");}
    private VBox telaVenda(){sessaoVenda=new ComboBox<>();assentoVenda=new ComboBox<>();vendaFilme=label("Filme: -",TEXT,14,true);vendaHorario=label("Horário: -",MUTED,13,false);vendaDisponibilidade=label("Disponíveis: -",MUTED,13,false);vendaPreco=label("Valor do Ingresso: R$ 0,00",GOLD,14,true);sessaoVenda.setMaxWidth(Double.MAX_VALUE);assentoVenda.setMaxWidth(Double.MAX_VALUE);sessaoVenda.setOnAction(e->atualizarAssentos());assentoVenda.setOnAction(e->destacarAssento());Button vender=button("Confirmar Compra de Ingresso",GREEN);vender.setOnAction(e->realizarVenda());VBox form=card("Dados da Compra",campo("1. Selecione a Sessão (Dropdown)",sessaoVenda),campo("2. Assento Disponível (Dropdown ou Mapa)",assentoVenda),vendaFilme,vendaHorario,vendaDisponibilidade,vendaPreco,vender);form.setPrefWidth(350);
        Label screen=label("TELA DE PROJEÇÃO",MUTED,12,true);screen.setMaxWidth(Double.MAX_VALUE);screen.setAlignment(Pos.CENTER);screen.setPadding(new Insets(12));screen.setStyle("-fx-background-color:"+INPUT+";-fx-border-color:"+GOLD+" transparent transparent transparent;-fx-border-width:3 0 0 0;");mapaAssentos=new FlowPane(10,10);mapaAssentos.setAlignment(Pos.CENTER);VBox map=card("Mapa Interativo de Assentos",screen,mapaAssentos,label("🟢 Disponível     🟡 Selecionado     🔴 Ocupado",MUTED,12,false));HBox row=new HBox(14,form,map);HBox.setHgrow(map,Priority.ALWAYS);return page(row,"VENDER");}
    private VBox telaCancelamento(){sessaoCancel=new ComboBox<>();ingressoCancel=new ComboBox<>();sessaoCancel.setMaxWidth(Double.MAX_VALUE);ingressoCancel.setMaxWidth(Double.MAX_VALUE);sessaoCancel.setOnAction(e->atualizarIngressos());statusPrazo=label("Selecione uma sessão para verificar o prazo...",TEXT,13,true);Button cancelar=button("Cancelar Ingresso e Liberar Assento",RED);cancelar.setOnAction(e->realizarCancelamento());VBox box=card("Cancelamento de Ingressos (Regra: até 2h antes do início)",campo("1. Selecione a Sessão (Dropdown)",sessaoCancel),campo("2. Selecione o Ingresso Comprado (Dropdown)",ingressoCancel),statusPrazo,cancelar);box.setMaxWidth(650);VBox wrap=new VBox(box);wrap.setAlignment(Pos.CENTER);return page(wrap,"CANCELAR");}
    private VBox telaRelatorio(){kpiSessoes=label("0",TEXT,22,true);kpiVendidos=label("0",TEXT,22,true);kpiOcupacao=label("0%",TEXT,22,true);kpiTotal=label("R$ 0,00",TEXT,22,true);HBox kpis=new HBox(12,kpi("SESSÕES ATIVAS",kpiSessoes),kpi("INGRESSOS VENDIDOS",kpiVendidos),kpi("OCUPAÇÃO MÉDIA",kpiOcupacao),kpi("ARRECADAÇÃO TOTAL",kpiTotal));tabelaRelatorio=table();col(tabelaRelatorio,"Sessão / Filme / Sala",s->"Sessão #"+s.getId()+" — "+s.getFilme().getTitulo()+" (Sala "+s.getSala().getNumero()+")");col(tabelaRelatorio,"Qtd. Vendidos",s->s.getIngressosVendidos().size()+" / "+s.getSala().getCapacidadeAssentos());col(tabelaRelatorio,"Assentos Ocupados",s->s.getAssentosOcupados().isEmpty()?"Nenhum":s.getAssentosOcupados().toString());col(tabelaRelatorio,"Valor Arrecadado",s->String.format("R$ %.2f",s.getTotalArrecadado()));Button refresh=button("Atualizar Dados",INPUT);refresh.setOnAction(e->atualizarRelatorio());VBox list=card("Detalhamento de Vendas por Sessão",refresh,tabelaRelatorio);VBox page=new VBox(14,kpis,list);page.setUserData("RELATORIO");page.setVisible(false);VBox.setVgrow(list,Priority.ALWAYS);return page;}

    private void cadastrarFilme(){try{String t=titulo.getText().trim(),s=sinopse.getText().trim();int d=Integer.parseInt(duracao.getText().trim());if(t.isEmpty()||s.isEmpty()||d<=0){aviso("Preencha todos os campos corretamente!");return;}filmes.add(new Filme(t,genero.getValue(),d,classificacao.getValue(),s));limparFilme();atualizarTudo();sucesso("Filme cadastrado com sucesso!");}catch(NumberFormatException e){aviso("Informe uma duração numérica válida em minutos.");}}
    private void alterarFilme(){Filme f=tabelaFilmes.getSelectionModel().getSelectedItem();if(f==null){aviso("Selecione um filme na tabela ao lado para alterar.");return;}try{int d=Integer.parseInt(duracao.getText().trim());if(titulo.getText().trim().isEmpty()||sinopse.getText().trim().isEmpty()||d<=0)throw new NumberFormatException();f.setTitulo(titulo.getText().trim());f.setGenero(genero.getValue());f.setDuracaoMinutos(d);f.setClassificacaoIndicativa(classificacao.getValue());f.setSinopse(sinopse.getText().trim());atualizarTudo();sucesso("Filme atualizado com sucesso!");}catch(NumberFormatException e){aviso("Informe os campos e uma duração válida.");}}
    private void excluirFilme(){Filme f=tabelaFilmes.getSelectionModel().getSelectedItem();if(f==null){aviso("Selecione um filme na tabela ao lado para excluir.");return;}if(sessoes.stream().anyMatch(s->s.getFilme().equals(f))){erro("Não é possível excluir: existem sessões vinculadas a este filme.");return;}filmes.remove(f);limparFilme();atualizarTudo();sucesso("Filme excluído com sucesso!");}
    private void limparFilme(){titulo.clear();duracao.clear();sinopse.clear();tabelaFilmes.getSelectionModel().clearSelection();}
    private void cadastrarSessao(){try{if(salaSessao.getValue()==null||filmeSessao.getValue()==null){aviso("Selecione uma sala e um filme.");return;}LocalDateTime dh=LocalDateTime.parse(data.getText().trim()+" "+hora.getText().trim(),dtf);double p=Double.parseDouble(preco.getText().trim().replace(',','.'));if(p<=0){aviso("O preço deve ser maior que zero.");return;}sessoes.add(new Sessao(filmeSessao.getValue(),salaSessao.getValue(),dh,p));atualizarTudo();sucesso("Sessão cadastrada com sucesso!");}catch(DateTimeParseException e){aviso("Data ou horário inválido! Use dd/MM/yyyy e HH:mm.");}catch(NumberFormatException e){aviso("Informe um preço numérico válido.");}}
    private void atualizarAssentos(){assentoVenda.getItems().clear();mapaAssentos.getChildren().clear();botoesAssentos.clear();Sessao s=sessaoVenda.getValue();if(s==null){vendaFilme.setText("Nenhuma sessão disponível");return;}for(int n=1;n<=s.getSala().getCapacidadeAssentos();n++){final int num=n;Button b=new Button(String.format("%02d",n));b.setPrefSize(55,42);boolean ocupado=s.getAssentosOcupados().contains(n);b.setDisable(ocupado);b.setStyle("-fx-background-color:"+(ocupado?RED:GREEN)+";-fx-text-fill:white;-fx-font-weight:bold;");if(!ocupado){assentoVenda.getItems().add(n);b.setOnAction(e->assentoVenda.setValue(num));}botoesAssentos.put(n,b);mapaAssentos.getChildren().add(b);}vendaFilme.setText(s.getFilme().getTitulo()+" (Sala "+s.getSala().getNumero()+")");vendaHorario.setText("Exibição: "+s.getDataHora().format(dtf));vendaDisponibilidade.setText("Assentos livres: "+s.getAssentosDisponiveis().size()+" de "+s.getSala().getCapacidadeAssentos());vendaPreco.setText(String.format("Valor do Ingresso: R$ %.2f",s.getPrecoIngresso()));destacarAssento();}
    private void destacarAssento(){Integer sel=assentoVenda.getValue();for(Map.Entry<Integer,Button> e:botoesAssentos.entrySet()){Button b=e.getValue();if(!b.isDisabled())b.setStyle("-fx-background-color:"+(Objects.equals(sel,e.getKey())?GOLD:GREEN)+";-fx-text-fill:"+(Objects.equals(sel,e.getKey())?BG:"white")+";-fx-font-weight:bold;");}}
    private void realizarVenda(){Sessao s=sessaoVenda.getValue();Integer a=assentoVenda.getValue();if(s==null||a==null){aviso("Não há sessão ou assento disponível selecionado.");return;}try{Ingresso ing=s.venderIngresso(a);atualizarTudo();sucesso("Compra confirmada!\n"+ing);}catch(Exception e){erro(e.getMessage());}}
    private void atualizarIngressos(){ingressoCancel.getItems().clear();Sessao s=sessaoCancel.getValue();if(s==null){statusPrazo.setText("Nenhuma sessão cadastrada.");return;}ingressoCancel.getItems().setAll(s.getIngressosVendidos());Duration d=Duration.between(LocalDateTime.now(),s.getDataHora());long h=d.toHours(),m=d.minusHours(h).toMinutes();if(d.isNegative())statusPrazo.setText("PRAZO EXPIRADO: A sessão já foi iniciada.");else if(LocalDateTime.now().isAfter(s.getDataHora().minusHours(2)))statusPrazo.setText("BLOQUEADO: Faltam "+h+"h "+m+"min (mínimo exigido: 2h00).");else statusPrazo.setText("PERMITIDO: Faltam "+h+"h "+m+"min para o início da sessão.");}
    private void realizarCancelamento(){Sessao s=sessaoCancel.getValue();Ingresso i=ingressoCancel.getValue();if(s==null||i==null){aviso("Selecione um ingresso válido para cancelar.");return;}try{s.cancelarIngresso(i);atualizarTudo();sucesso("Ingresso cancelado! O assento "+i.getNumeroAssento()+" voltou a ficar disponível.");}catch(Exception e){erro(e.getMessage());}}
    private void atualizarTudo(){atualizarFilmes();atualizarSessoes();atualizarVenda();atualizarCancelamento();atualizarRelatorio();}
    private void atualizarFilmes(){if(tabelaFilmes!=null)tabelaFilmes.getItems().setAll(filmes);}
    private void atualizarSessoes(){if(filmeSessao!=null)filmeSessao.getItems().setAll(filmes);if(tabelaSessoes!=null)tabelaSessoes.getItems().setAll(sessoes);}
    private void atualizarVenda(){if(sessaoVenda!=null){Sessao atual=sessaoVenda.getValue();sessaoVenda.getItems().setAll(sessoes);if(atual!=null)sessaoVenda.setValue(atual);if(sessaoVenda.getValue()==null&&!sessoes.isEmpty())sessaoVenda.getSelectionModel().selectFirst();atualizarAssentos();}}
    private void atualizarCancelamento(){if(sessaoCancel!=null){Sessao atual=sessaoCancel.getValue();sessaoCancel.getItems().setAll(sessoes);if(atual!=null)sessaoCancel.setValue(atual);if(sessaoCancel.getValue()==null&&!sessoes.isEmpty())sessaoCancel.getSelectionModel().selectFirst();atualizarIngressos();}}
    private void atualizarRelatorio(){if(tabelaRelatorio==null)return;tabelaRelatorio.getItems().setAll(sessoes);int vendidos=0,cap=0;double total=0;for(Sessao s:sessoes){vendidos+=s.getIngressosVendidos().size();cap+=s.getSala().getCapacidadeAssentos();total+=s.getTotalArrecadado();}kpiSessoes.setText(""+sessoes.size());kpiVendidos.setText(""+vendidos);kpiOcupacao.setText(String.format("%.1f%%",cap==0?0:vendidos*100.0/cap));kpiTotal.setText(String.format("R$ %.2f",total));}

    private VBox page(javafx.scene.Node content,String id){VBox p=new VBox(content);p.setUserData(id);p.setVisible(false);VBox.setVgrow(content,Priority.ALWAYS);return p;}
    private VBox card(String title,javafx.scene.Node... nodes){VBox b=new VBox(12);b.setPadding(new Insets(18));b.setStyle("-fx-background-color:"+CARD+";-fx-background-radius:14;");Label t=label(title,TEXT,18,true);t.setPadding(new Insets(0,0,10,0));t.setMaxWidth(Double.MAX_VALUE);t.setStyle("-fx-border-color:transparent transparent "+BORDER+" transparent;-fx-border-width:0 0 1 0;");b.getChildren().add(t);b.getChildren().addAll(nodes);return b;}
    private VBox campo(String nome,javafx.scene.Node node){Label l=label(nome,MUTED,12,true);node.setStyle(node.getStyle()+";-fx-pref-width:100%;");if(node instanceof Region r)r.setMaxWidth(Double.MAX_VALUE);return new VBox(5,l,node);}
    private HBox kpi(String name,Label value){VBox v=new VBox(7,label(name,MUTED,11,true),value);v.setPadding(new Insets(14));v.setStyle("-fx-background-color:"+CARD+";-fx-background-radius:12;-fx-border-color:"+BLUE+" transparent transparent transparent;-fx-border-width:3 0 0 0;");HBox.setHgrow(v,Priority.ALWAYS);return new HBox(v);}
    private Label label(String s,String color,int size,boolean bold){Label l=new Label(s);l.setTextFill(Color.web(color));l.setStyle("-fx-font-size:"+size+"px;-fx-font-weight:"+(bold?"bold":"normal")+";");l.setWrapText(true);return l;}
    private TextField field(){TextField f=new TextField();styleInput(f);return f;}
    private void styleInput(Control c){c.setStyle("-fx-background-color:"+INPUT+";-fx-text-fill:"+TEXT+";-fx-prompt-text-fill:"+MUTED+";-fx-border-color:"+BORDER+";-fx-border-radius:4;-fx-background-radius:4;");}
    private ComboBox<String> combo(String... values){ComboBox<String> c=new ComboBox<>(FXCollections.observableArrayList(values));c.setMaxWidth(Double.MAX_VALUE);styleInput(c);return c;}
    private Button button(String text,String color){Button b=new Button(text);b.setMaxWidth(Double.MAX_VALUE);b.setStyle("-fx-background-color:"+color+";-fx-text-fill:"+(color.equals(GOLD)?BG:"white")+";-fx-font-weight:bold;-fx-padding:10 14;-fx-background-radius:6;");return b;}
    private <T> TableView<T> table(){TableView<T> t=new TableView<>();t.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);t.setStyle("-fx-background-color:"+CARD+";-fx-control-inner-background:"+CARD+";-fx-text-fill:"+TEXT+";-fx-table-cell-border-color:"+BORDER+";");return t;}
    private <T> void col(TableView<T> t,String name,java.util.function.Function<T,String> fn){TableColumn<T,String> c=new TableColumn<>(name);c.setCellValueFactory(v->new javafx.beans.property.SimpleStringProperty(fn.apply(v.getValue())));t.getColumns().add(c);}
    private void sucesso(String m){alert(Alert.AlertType.INFORMATION,"Sucesso",m);}private void aviso(String m){alert(Alert.AlertType.WARNING,"Atenção",m);}private void erro(String m){alert(Alert.AlertType.ERROR,"Operação Bloqueada",m);}private void alert(Alert.AlertType type,String title,String msg){Alert a=new Alert(type,msg);a.setTitle(title);a.setHeaderText(null);a.showAndWait();}
    public static void main(String[] args){launch(args);}
}
