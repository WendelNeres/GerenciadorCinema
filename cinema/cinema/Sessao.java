package cinema;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sessao {
    private static int contadorId = 1;

    private final int id;
    private Filme filme;
    private final Sala sala;
    private LocalDateTime dataHora;
    private double precoIngresso;
    private final List<Ingresso> ingressosVendidos;

    public Sessao(Filme filme, Sala sala, LocalDateTime dataHora, double precoIngresso) {
        this.id = contadorId++;
        this.filme = filme;
        this.sala = sala;
        this.dataHora = dataHora;
        this.precoIngresso = precoIngresso;
        this.ingressosVendidos = new ArrayList<>();
    }

    public int getId() { return id; }
    public Filme getFilme() { return filme; }
    public Sala getSala() { return sala; }
    public LocalDateTime getDataHora() { return dataHora; }
    public double getPrecoIngresso() { return precoIngresso; }

    public List<Ingresso> getIngressosVendidos() {
        return Collections.unmodifiableList(ingressosVendidos);
    }

    public List<Integer> getAssentosOcupados() {
        List<Integer> ocupados = new ArrayList<>();
        for (Ingresso ing : ingressosVendidos) {
            ocupados.add(ing.getNumeroAssento());
        }
        Collections.sort(ocupados);
        return ocupados;
    }

    public List<Integer> getAssentosDisponiveis() {
        List<Integer> ocupados = getAssentosOcupados();
        List<Integer> disponiveis = new ArrayList<>();
        for (int i = 1; i <= sala.getCapacidadeAssentos(); i++) {
            if (!ocupados.contains(i)) {
                disponiveis.add(i);
            }
        }
        return disponiveis;
    }

    public Ingresso venderIngresso(int numeroAssento) {
        if (ingressosVendidos.size() >= sala.getCapacidadeAssentos()) {
            throw new IllegalStateException("Sessão lotada! Não há mais assentos disponíveis.");
        }
        if (numeroAssento < 1 || numeroAssento > sala.getCapacidadeAssentos()) {
            throw new IllegalArgumentException("Número de assento inválido para esta sala.");
        }
        if (getAssentosOcupados().contains(numeroAssento)) {
            throw new IllegalStateException("O assento " + numeroAssento + " já está ocupado.");
        }

        Ingresso novo = new Ingresso(numeroAssento, precoIngresso);
        ingressosVendidos.add(novo);
        return novo;
    }

    public void cancelarIngresso(Ingresso ingresso) {
        LocalDateTime horarioLimite = dataHora.minusHours(2);
        if (LocalDateTime.now().isAfter(horarioLimite)) {
            throw new IllegalStateException(
                "Cancelamento não permitido! Só é possível cancelar com no mínimo 2 horas de antecedência do início da sessão."
            );
        }
        if (!ingressosVendidos.remove(ingresso)) {
            throw new IllegalArgumentException("Ingresso não encontrado nesta sessão.");
        }
    }

    public double getTotalArrecadado() {
        double total = 0.0;
        for (Ingresso ing : ingressosVendidos) {
            total += ing.getValorPago();
        }
        return total;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return "Sessão #" + id + " | " + filme.getTitulo() + " | Sala " + sala.getNumero()
                + " | " + dataHora.format(fmt) + " | R$ " + String.format("%.2f", precoIngresso);
    }
}