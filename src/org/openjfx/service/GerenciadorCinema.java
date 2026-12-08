package org.openjfx.service;

import org.openjfx.model.Filme;
import org.openjfx.model.Ingresso;
import org.openjfx.model.Sala;
import org.openjfx.model.Sessao;
import org.openjfx.repository.CinemaRepository;

import java.time.LocalDateTime;
import java.util.List;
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


    public static void main(String[] args) {
        GerenciadorCinema gerenciadorCinema = new GerenciadorCinema();
        gerenciadorCinema.cinemaRepository.carregarSalas();
        for(Sala sala :  gerenciadorCinema.cinemaRepository.getListaDeSalas()){
            System.out.println(
                    "Sala: " + sala.getNumeroDaSala() +  "| Assentos: " + sala.getQuantidadeAssentos()
            );
        }
    }




}
