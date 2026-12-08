package org.openjfx.model;

import java.time.LocalDateTime;

public class Sessao {
    private Sala salaProjecao;
    private LocalDateTime dataHoraSessao;
    private double precoIngresso;
    private Filme filme;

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
}
