package org.openjfx.model;

import java.util.ArrayList;
import java.util.List;

public class Sala {
    private final int numeroDaSala;
    private final int quantidadeAssentos;
    List<Filme> filmesEmCartas;
    private int ingressosVendidos;

    public Sala(int numeroDaSala, int quantidadeAssentos) {
        this.numeroDaSala = numeroDaSala;
        this.quantidadeAssentos = quantidadeAssentos;
        filmesEmCartas = new ArrayList<>();
       ingressosVendidos = 0;
    }

    public int getIngressosVendidos() {
        return ingressosVendidos;
    }

    public void IngressoVendido() {
        ingressosVendidos++;
    }

    public int getNumeroDaSala() {
        return numeroDaSala;
    }

    public int getQuantidadeAssentos() {
        return quantidadeAssentos;
    }

    public List<Filme> getFilmesEmCartas() {
        return filmesEmCartas;
    }

    public void setFilmesEmCartas(List<Filme> filmesEmCartas) {
        filmesEmCartas = filmesEmCartas;
    }
}
