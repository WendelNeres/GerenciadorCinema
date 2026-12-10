package org.openjfx.service;

import org.openjfx.model.Filme;
import org.openjfx.model.Ingresso;
import org.openjfx.model.Sala;
import org.openjfx.model.Sessao;
import org.openjfx.repository.CinemaRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class GerenciadorCinema {
    CinemaRepository cinemaRepository ;



    public GerenciadorCinema(){
        cinemaRepository = new CinemaRepository();
    }

    public void cadastraFilme (Filme filme){

    }
    public void atualizarFilme (Filme filme){}
    public void removeFilme(Filme filme){}

    public void adicionaFilmeEmCartaz(Filme filme, int numeroSala){}
    public void removeFilmeEmCartaz(Filme filme, int numeroSala){}
    public void cadastraSessao (Sessao sessao){}

    public void compraIngresso(Sessao sessao, int numeroAssento){}

    public void cancelaIngresso(Ingresso ingresso){}

    public void geraRelatorio(Sessao sessao){}




    ///Teste de Carregamento dos arquivos

    public static void main(String[] args) {
        GerenciadorCinema gerenciadorCinema = new GerenciadorCinema();
        gerenciadorCinema.cinemaRepository.carregarSalas();
        gerenciadorCinema.cinemaRepository.carregarFilmes();
        gerenciadorCinema.cinemaRepository.carregarSessoes();
        gerenciadorCinema.cinemaRepository.carregarIngressos();


        gerenciadorCinema.cinemaRepository.salvarFilme();
        gerenciadorCinema.cinemaRepository.salvarSessao();
        gerenciadorCinema.cinemaRepository.salvarIngresso();

        /*
        for (Filme filme : gerenciadorCinema.cinemaRepository.getListaDeFilmes()){
            System.out.println(
                    "Filme: " + filme.getTitulo() + " -- Genero: " + filme.getGenero() + "-- Duracao: " + filme.getDuracaoMinutos()
                    + "-- Classificacao Indicativa: " + filme.getClassificacaoIndicativa() + "-- Sinopse: " + filme.getSinopse()
            );
        }

        System.out.println("");
        System.out.println("");
        for(Sala sala :  gerenciadorCinema.cinemaRepository.getListaDeSalas()){
            System.out.println(
                    "Sala: " + sala.getNumeroDaSala() +  "| Assentos: " + sala.getQuantidadeAssentos()
            );
        }
        System.out.println("");
        System.out.println("");

        for (Sessao sessao : gerenciadorCinema.cinemaRepository.getListaDeSessoes()){
            System.out.println("Filme: " + sessao.getFilme().getTitulo());
            for (Ingresso ingresso :  sessao.getIngressosVendidos()){
                System.out.println("Numero do Assento: " + ingresso.getNumeroAssento() + "| Ativo: " + ingresso.isAtivo());
            }
        }


        Sala sala = gerenciadorCinema.cinemaRepository.getListaDeSalas().get(0);
        Filme filme = gerenciadorCinema.cinemaRepository.getListaDeFilmes().get(0);


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

        String dataHoraFormatada = LocalDateTime.now().format(formatter);

        Sessao sessao = new Sessao(sala,filme,LocalDateTime.parse(dataHoraFormatada),12);
        gerenciadorCinema.cinemaRepository.salvarSessao(sessao);
        System.out.println("Sessao salva");
*/






    }




}
