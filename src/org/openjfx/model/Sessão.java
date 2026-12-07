package org.openjfx.model;

import java.time.LocalDateTime;

public class Sessão {

    private Sala salaProjecao;

    private LocalDateTime dataHoraSessao;
    private double precoIngresso;

    public Sessão(Sala salaProjecao, LocalDateTime dataHoraSessao, double precoIngresso) {

        this.salaProjecao = salaProjecao;
        this.dataHoraSessao = dataHoraSessao;
        this.precoIngresso = precoIngresso;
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
