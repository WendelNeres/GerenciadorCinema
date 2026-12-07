package org.openjfx.model;

public class Sala {
    private final int numero;
    private final int quantidadeAssentos;

    public Sala(int numero, int quantidadeAssentos) {
        this.numero = numero;
        this.quantidadeAssentos = quantidadeAssentos;
    }

    public int getNumero() {
        return numero;
    }

    public int getQuantidadeAssentos() {
        return quantidadeAssentos;
    }
}
