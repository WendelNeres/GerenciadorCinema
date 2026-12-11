package org.openjfx.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Sessao {
    private final int id;
    private Sala salaProjecao;
    private Filme filme;
    private LocalDateTime dataHoraSessao;
    private double precoIngresso;

    private List<Ingresso> ingressosVendidos;

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public Sessao(int id, Sala salaProjecao,Filme filme, LocalDateTime dataHoraSessao, double precoIngresso ) {
        this.id = id;
        this.salaProjecao = salaProjecao;
        this.dataHoraSessao = dataHoraSessao;
        this.precoIngresso = precoIngresso;
        this.filme = filme;
        this.ingressosVendidos = new ArrayList<Ingresso>();
    }

    public int getId(){
        return id;
    }
    public Sala getSalaProjecao() {
        return salaProjecao;
    }

    public void setSalaProjecao(Sala salaProjecao) {
        this.salaProjecao = salaProjecao;
    }

    public LocalDateTime getDataHoraSessao() {
        return dataHoraSessao;
    }

    public void setDataHoraSessao(LocalDateTime dataHoraSessao) {
        this.dataHoraSessao = dataHoraSessao;
    }

    public double getPrecoIngresso() {
        return precoIngresso;
    }

    public void setPrecoIngresso(double precoIngresso) {
        this.precoIngresso = precoIngresso;
    }

    public List<Ingresso> getIngressosVendidos() {
        return ingressosVendidos;
    }

    @Override
    public String toString() {
        return filme.getTitulo() + " - "
                + dataHoraSessao.format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
        );
    }
}
