package org.openjfx.model;

import java.util.ArrayList;
import java.util.List;

public class Sala {
    private final int numeroDaSala;
    private final int quantidadeAssentos;

    public Sala(int numeroDaSala, int quantidadeAssentos) {
        this.numeroDaSala = numeroDaSala;
        this.quantidadeAssentos = quantidadeAssentos;
    }

    public int getNumeroDaSala() {
        return numeroDaSala;
    }

    public int getQuantidadeAssentos() {
        return quantidadeAssentos;
    }

    @Override
    public String toString() {
        return "Sala " + numeroDaSala;
    }


}
