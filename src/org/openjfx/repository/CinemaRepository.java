package org.openjfx.repository;

import org.openjfx.model.Filme;
import org.openjfx.model.Ingresso;
import org.openjfx.model.Sala;
import org.openjfx.model.Sessao;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CinemaRepository {

    //Classe para carregar os arquivos com os Dados

    private List<Sala> listaDeSalas;
    private List<Filme> listaDeFilmes;
    private List<Sessao> listaDeSessoes;


    public CinemaRepository(){
        this.listaDeSalas = new ArrayList<>();
        this.listaDeFilmes = new ArrayList<>();
        this.listaDeSessoes = new ArrayList<>();
    }
    public void carregarSalas() {
        String path = "C:\\Users\\wende\\Desktop\\projetos Spring\\GerenciadorCinema\\src\\org\\openjfx\\repository\\Salas.txt";
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String linha = "";

            while ((linha = bufferedReader.readLine()) != null) {
                    String [] linhaSeparada = linha.split(";");
                    int numeroDaSala = Integer.parseInt(linhaSeparada[0]);
                    int quatidadeAssentos = Integer.parseInt(linhaSeparada[1]);
                    Sala sala = new Sala(numeroDaSala, quatidadeAssentos);
                    listaDeSalas.add(sala);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public void salvarFilme(){
        String path = "C:\\Users\\wende\\Desktop\\projetos Spring\\GerenciadorCinema\\src\\org\\openjfx\\repository\\Filmes.txt";
        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(path))){
                for (Filme filme : listaDeFilmes) {
                    String linha = filme.getId() + ";" + filme.getTitulo() + ";" + filme.getGenero() + ";"
                            + filme.getDuracaoMinutos() + ";" + filme.getClassificacaoIndicativa() + ";" + filme.getSinopse();
                    bufferedWriter.write(linha);
                    bufferedWriter.newLine();
                }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }

    public void carregarFilmes(){
        String path = "C:\\Users\\wende\\Desktop\\projetos Spring\\GerenciadorCinema\\src\\org\\openjfx\\repository\\Filmes.txt";
        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(path))){
            String linha = "";
            while ((linha = bufferedReader.readLine()) != null){
                String[] linhaQuebrada = linha.split(";", 6);
                Filme filme = new Filme(Integer.parseInt(linhaQuebrada[0]), linhaQuebrada[1], linhaQuebrada[2],
                        Integer.parseInt(linhaQuebrada[3]),
                        Integer.parseInt(linhaQuebrada[4]), linhaQuebrada[5] );
                listaDeFilmes.add(filme);
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }

    public void salvarSessao(){
        String path = "C:\\Users\\wende\\Desktop\\projetos Spring\\GerenciadorCinema\\src\\org\\openjfx\\repository\\Sessoes.txt";
        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(path))){
            for (Sessao sessao : listaDeSessoes) {
                String linha = sessao.getId() + ";" + sessao.getSalaProjecao().getNumeroDaSala() + ";" + sessao.getFilme().getId() + ";"
                        + sessao.getDataHoraSessao() + ";" + sessao.getPrecoIngresso();
                bufferedWriter.write(linha);
                bufferedWriter.newLine();
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }

    public void carregarSessoes(){
        String path = "C:\\Users\\wende\\Desktop\\projetos Spring\\GerenciadorCinema\\src\\org\\openjfx\\repository\\Sessoes.txt";
        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String linha = "";
            while ((linha = bufferedReader.readLine()) != null){
                String[] linhaQuebrada = linha.split(";", 5);

                Sala salaEncontrada = null;
                Filme filmeEncontrado = null;
                int idSessao = Integer.parseInt(linhaQuebrada[0]);
                int numeroDaSala = Integer.parseInt(linhaQuebrada[1]);
                int idFilme = Integer.parseInt(linhaQuebrada[2]);
                LocalDateTime data =  LocalDateTime.parse(linhaQuebrada[3]);
                double valorIngresso = Double.parseDouble(linhaQuebrada[4]);

                //Busca a sala correspondente na lista de salas
                for (Sala sala : listaDeSalas){
                    if (sala.getNumeroDaSala() == numeroDaSala){
                        salaEncontrada = sala;
                        break;
                    }
                }
                for (Filme filme : listaDeFilmes){
                    if (filme.getId() == idFilme){
                        filmeEncontrado = filme;
                        break;
                    }
                }
                if (salaEncontrada == null || filmeEncontrado == null) throw new RuntimeException("Sala ou Filme não encontrado");
                if (listaDeFilmes.size() > 0 && listaDeSalas.size() > 0) {
                        Sessao sessao = new Sessao(idSessao, salaEncontrada, filmeEncontrado,data, valorIngresso );
                        listaDeSessoes.add(sessao);
                }else throw new RuntimeException("Lista de salas ou Filmes está vazia");
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }



    public void salvarIngresso(){
        String path = "C:\\Users\\wende\\Desktop\\projetos Spring\\GerenciadorCinema\\src\\org\\openjfx\\repository\\Ingressos.txt";
        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(path))){

            for (int i = 0; i < listaDeSessoes.size() ; i++){
                Sessao sessao = listaDeSessoes.get(i);
                for (Ingresso ingresso : sessao.getIngressosVendidos()) {
                    String linha = sessao.getId() + ";" + ingresso.getNumeroAssento()
                            + ";" + ingresso.getValorPago() + ";" + ingresso.isAtivo();
                    bufferedWriter.write(linha);
                    bufferedWriter.newLine();
                }
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }

    }



    public void carregarIngressos(){
        String path = "C:\\Users\\wende\\Desktop\\projetos Spring\\GerenciadorCinema\\src\\org\\openjfx\\repository\\Ingressos.txt";
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))){
            String linha= "";
            //leitura do arquivo
            while ((linha = bufferedReader.readLine()) != null){
                String[] linhaQuebrada = linha.split(";", 4);
                int idSessao = Integer.parseInt(linhaQuebrada[0]);
                Sessao sessaoEncontrada = null;
                //procura na lista de sessoes uma sessao com o mesmo id do arquivo
                for (Sessao sessao : listaDeSessoes){
                    if (sessao.getId() == idSessao){
                        sessaoEncontrada = sessao;
                        break;
                    }
                }

                if (sessaoEncontrada != null){
                    //cria um objeto para adicionar na lista de ingressos vendidos da sessao encontrada
                    Ingresso ingresso = new Ingresso(sessaoEncontrada,Integer.parseInt(linhaQuebrada[1]),
                            Double.parseDouble(linhaQuebrada[2]));

                    ingresso.setAtivo(Boolean.parseBoolean(linhaQuebrada[3]));
                    sessaoEncontrada.getIngressosVendidos().add(ingresso);

                }else throw new RuntimeException("Sessao nao encontrada");

            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }


    public int gerarProximoIdSessao() {
        int maiorId = 1000;
        for (Sessao sessao : listaDeSessoes) {
            if (sessao.getId() > maiorId) {
                maiorId = sessao.getId();
            }
        }
        return maiorId + 1;
    }

    public int gerarProximoIdFilme() {
        int maiorId = 100;
        for (Filme filme : listaDeFilmes) {
            if (filme.getId() > maiorId) {
                maiorId = filme.getId();
            }
        }
        return maiorId + 1;
    }


    public List<Sala> getListaDeSalas(){
        return listaDeSalas;
    }

    public List<Filme> getListaDeFilmes(){
        return listaDeFilmes;
    }

    public List<Sessao> getListaDeSessoes(){
        return listaDeSessoes;
    }
}
