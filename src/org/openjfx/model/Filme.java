package org.openjfx.model;


public class Filme {
    private final int id;
    private String titulo;
    private String genero;
    private int duracaoMinutos;
    private int classificacaoIndicativa;
    private String sinopse;


    public Filme(int id,String titulo, String genero, int duracaoMinutos, int classificacaoIndicativa, String sinopse) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.duracaoMinutos = duracaoMinutos;
        this.classificacaoIndicativa = classificacaoIndicativa;
        this.sinopse = sinopse;
    }
    public int getId(){
        return id;
    }
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public void setDuracao(int duracaoMinutos) {
        this.duracaoMinutos = duracaoMinutos;
    }

    public int getClassificacaoIndicativa() {
        return classificacaoIndicativa;
    }

    public void setClassificacaoIndicativa(int classificacaoIndicativa) {
        this.classificacaoIndicativa = classificacaoIndicativa;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }


    @Override
    public String toString() {
        return titulo;
    }
}
