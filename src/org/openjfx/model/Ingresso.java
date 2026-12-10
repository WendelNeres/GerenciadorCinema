package org.openjfx.model;

public class Ingresso {
    private Sessao sessao;
    private int numeroAssento;
    private double valorPago;
    private boolean ativo;

    public Ingresso(Sessao sessao, int numeroAssento, double valorPago) {
        this.sessao = sessao;
        this.numeroAssento = numeroAssento;
        this.valorPago = valorPago;
        this.ativo = true;
    }

    public Sessao getSessao() {
        return sessao;
    }


    public int getNumeroAssento() {
        return numeroAssento;
    }


    public double getValorPago() {
        return valorPago;
    }


    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }


}
