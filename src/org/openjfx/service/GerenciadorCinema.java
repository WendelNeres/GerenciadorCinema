package org.openjfx.service;

import org.openjfx.model.Filme;
import org.openjfx.model.Ingresso;
import org.openjfx.model.Sala;
import org.openjfx.model.Sessao;
import org.openjfx.repository.CinemaRepository;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class GerenciadorCinema {
    private CinemaRepository cinemaRepository ;


    public GerenciadorCinema(CinemaRepository cinemaRepository){
        this.cinemaRepository  = cinemaRepository;
    }

    public void cadastraFilme(String titulo, String genero, int duracaoMinutos, int classificacaoIndicativa,
                              String sinopse) throws IOException {


        int id = cinemaRepository.gerarProximoIdFilme();
        Filme filme = new Filme(id, titulo, genero, duracaoMinutos, classificacaoIndicativa, sinopse);
        cinemaRepository.getListaDeFilmes().add(filme);
        cinemaRepository.salvarFilme();
    }
    public void atualizarFilme (Filme filme) throws IOException{
        if (cinemaRepository.getListaDeFilmes().contains(filme)){
            cinemaRepository.salvarFilme();
        }else throw new IOException("Filme não encontrado no arquivo");
    }
    public void removeFilme(Filme filme) throws IOException, RuntimeException{
        if (!cinemaRepository.getListaDeFilmes().contains(filme)){
            throw new IOException("Filme não encontrado!");
        }

        for (Sessao sessao : cinemaRepository.getListaDeSessoes()){
            if (sessao.getFilme().equals(filme)) {
                throw new RuntimeException("Não é possível remover. "
                        + "O filme possui sessões cadastradas.");
            }
        }
        cinemaRepository.getListaDeFilmes().remove(filme);
        cinemaRepository.salvarFilme();
        System.out.println("Filme removido");
    }

    public void adicionaFilmeEmCartaz(Filme filme, int numeroSala){}
    public void removeFilmeEmCartaz(Filme filme, int numeroSala){}
    public void cadastraSessao (Sessao sessao){

    }

    public void compraIngresso(Sessao sessao, int numeroAssento){}

    public void cancelaIngresso(Ingresso ingresso){}

    public void geraRelatorio(Sessao sessao){}


    public static void main(String[] args) throws IOException {
      //  System.out.println(System.getProperty("user.dir"));

        try {
            CinemaRepository repository = new CinemaRepository();

            repository.carregarSalas();
            repository.carregarFilmes();
            repository.carregarSessoes();
            repository.carregarIngressos();

            GerenciadorCinema gerenciadorCinema = new GerenciadorCinema(repository);


          //  Filme filme = new Filme("Oppenheimer", "Drama", 180,"A história do físico responsável pelo projeto Manhattan.");

          //  gerenciadorCinema.cadastraFilme(filme);
          //  System.out.println("Filme Cadastrado");

            Filme filme = repository.getListaDeFilmes().get(0);

            filme.setTitulo("Interestelar - Edição Especial");
            filme.setGenero("Ficção Científica");

            gerenciadorCinema.atualizarFilme(filme);

            gerenciadorCinema.removeFilme(filme);


        }catch (IOException e){
            System.out.println(e.getMessage());
        }







    }

}





