package org.openjfx.model;

public class RelatorioSessao {

    private Sessao sessao;
    private int ingressosVendidos;
    private int ingressosCancelados;
    private double faturamentoTotal;

    public RelatorioSessao(Sessao sessao, int ingressosVendidos, int ingressosCancelados, double faturamentoTotal) {
        this.sessao = sessao;
        this.ingressosVendidos = ingressosVendidos;
        this.ingressosCancelados = ingressosCancelados;
        this.faturamentoTotal = faturamentoTotal;
    }

    public Sessao getSessao() {
        return sessao;
    }

    public int getIngressosVendidos() {
        return ingressosVendidos;
    }

    public int getIngressosCancelados() {
        return ingressosCancelados;
    }

    public double getFaturamentoTotal() {
        return faturamentoTotal;
    }
}