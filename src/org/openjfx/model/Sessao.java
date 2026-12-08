package org.openjfx.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Sessao {
    private Sala salaProjecao;
    private LocalDateTime dataHoraSessao;
    private double precoIngresso;
    private Filme filme;
    private List<Ingresso> ingressosVendidos;

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public Sessao(Sala salaProjecao, LocalDateTime dataHoraSessao, double precoIngresso, Filme filme) {
        this.salaProjecao = salaProjecao;
        this.dataHoraSessao = dataHoraSessao;
        this.precoIngresso = precoIngresso;
        this.filme = filme;
        this.ingressosVendidos = new ArrayList<Ingresso>();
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
}
