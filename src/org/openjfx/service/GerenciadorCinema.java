package org.openjfx.service;

import org.openjfx.model.Filme;
import org.openjfx.model.Ingresso;
import org.openjfx.model.Sala;
import org.openjfx.model.Sessao;
import org.openjfx.repository.CinemaRepository;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class GerenciadorCinema {
    private CinemaRepository cinemaRepository ;


    public GerenciadorCinema(CinemaRepository cinemaRepository){
        this.cinemaRepository  = cinemaRepository;
    }


    public List<Sala> consultaSalas(){
        return cinemaRepository.getListaDeSalas();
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
                throw new IOException("Não é possível remover. "
                        + "O filme possui sessões cadastradas.");
            }
        }
        cinemaRepository.getListaDeFilmes().remove(filme);
        cinemaRepository.salvarFilme();
    }

    public List<Filme> consultarFilmes() {
        return cinemaRepository.getListaDeFilmes();
    }
    public void cadastraSessao (int idFilme, int numeroSala, LocalDateTime dataHoraSessao, double precoIngresso) throws IOException{
        Filme filmeEncontrado = null;
        Sala salaEncontrada = null;

        for (Filme filme : cinemaRepository.getListaDeFilmes()){
            if (filme.getId() == idFilme){
                filmeEncontrado = filme;
                break;
            }
        }
        for (Sala sala : cinemaRepository.getListaDeSalas()){
            if (sala.getNumeroDaSala() == numeroSala){
                salaEncontrada = sala;
                break;
            }
        }

        if (filmeEncontrado == null) throw new IOException("Filme não encontrado");
        if (salaEncontrada == null) throw new IOException("Sala não encontrada");
        if (precoIngresso <= 0 ) throw new IOException("Preco invalido para o ingresso");

        int id = cinemaRepository.gerarProximoIdSessao();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

        Sessao sessao = new Sessao(id, salaEncontrada, filmeEncontrado, LocalDateTime.parse(dataHoraSessao.format(formatter)), precoIngresso);

        cinemaRepository.getListaDeSessoes().add(sessao);
        cinemaRepository.salvarSessao();
    }

    public List<Sessao> consultarSessoes() {
        return cinemaRepository.getListaDeSessoes();
    }

    public Sessao buscarSessaoPorId(int idSessao){
        Sessao sessaoEncontrada = null;
        for (Sessao sessao : cinemaRepository.getListaDeSessoes()){
            if (sessao.getId() == idSessao){
                sessaoEncontrada = sessao;
                return sessaoEncontrada;
            }
        }
        return null;
    }

    public void compraIngresso(int idSessao, int numeroAssento) throws IOException{

        Sessao sessaoEncontrada = buscarSessaoPorId(idSessao);

        if (sessaoEncontrada == null) throw  new IOException("Sessao não encontrada");
        if ( numeroAssento < 1 || numeroAssento > sessaoEncontrada.getSalaProjecao().getQuantidadeAssentos()) {
            throw new IOException("Numero do Assento Invalido");
        }

        for (Ingresso ingresso : sessaoEncontrada.getIngressosVendidos()){
            if (ingresso.getNumeroAssento() == numeroAssento && ingresso.isAtivo()){
                throw new IOException("Assento já ocupado");
            }
        }

        Ingresso ingresso = new Ingresso(sessaoEncontrada, numeroAssento, sessaoEncontrada.getPrecoIngresso());

        sessaoEncontrada.getIngressosVendidos().add(ingresso);
        cinemaRepository.salvarIngresso();
        System.out.println("Ingresso comprado com sucesso!");
    }




    public void cancelaIngresso(int idSessao, int numeroAssento) throws IOException{

        Sessao sessaoEncontrada = buscarSessaoPorId(idSessao);

        if (sessaoEncontrada == null) throw  new IOException("Sessao não encontrada");
        if ( numeroAssento < 1 || numeroAssento > sessaoEncontrada.getSalaProjecao().getQuantidadeAssentos()) {
            throw new IOException("Numero do Assento Invalido");
        }


        LocalDateTime limiteCancelamento = sessaoEncontrada.getDataHoraSessao().minusHours(2);

        // Verifica se o prazo de cancelamento foi ultrapassado
        if (LocalDateTime.now().isAfter(limiteCancelamento)) {
           throw new IOException("Prazo Ultrapassado");
        }

        for (Ingresso ingresso : sessaoEncontrada.getIngressosVendidos()){
            if (ingresso.getNumeroAssento() == numeroAssento && ingresso.isAtivo()){
                ingresso.setAtivo(false);
                cinemaRepository.salvarIngresso();
                break;
            }
        }
    }

    public List<Ingresso> consultarIngressos() {
        List<Ingresso> ingressos = new ArrayList<>();

        for (Sessao sessao : cinemaRepository.getListaDeSessoes()) {
            ingressos.addAll(sessao.getIngressosVendidos());
        }

        return ingressos;
    }

    public void geraRelatorio(int idSessao) {

        Sessao sessao = buscarSessaoPorId(idSessao);

        if (sessao == null) {
            System.out.println("Sessão não encontrada!");
            return;
        }

        int ingressosVendidos = 0;
        int ingressosCancelados = 0;
        double faturamentoTotal = 0;

        for (Ingresso ingresso : sessao.getIngressosVendidos()) {

            if (ingresso.isAtivo()) {
                ingressosVendidos++;
                faturamentoTotal += ingresso.getValorPago();
            } else {
                ingressosCancelados++;
            }
        }

        System.out.println("\n===== RELATÓRIO DA SESSÃO =====");

        System.out.println("Filme: " + sessao.getFilme().getTitulo());
        System.out.println("ID da sessão: " + sessao.getId());
        System.out.println("Sala: " + sessao.getSalaProjecao().getNumeroDaSala());
        System.out.println("Data e horário: " + sessao.getDataHoraSessao());

        System.out.println("--------------------------------");

        System.out.println("Ingressos vendidos: " + ingressosVendidos);
        System.out.println("Ingressos cancelados: " + ingressosCancelados);

        System.out.printf("Faturamento total: R$ %.2f%n", faturamentoTotal);

        System.out.println("================================");
    }




}





