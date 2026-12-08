package org.openjfx.repository;

import org.openjfx.model.Sala;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CinemaRepository {

    //Classe para carregar os arquivos com os Dados

    private List<Sala> listaDeSalas;



    public CinemaRepository(){
        this.listaDeSalas = new ArrayList<>();
    }
    public void carregarSalas() {
        String path = "C:\\Users\\wende\\Desktop\\projetos Spring\\GerenciadorCinema\\src\\org\\openjfx\\repository\\Salas.txt";
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String linha = "";

            while ((linha = bufferedReader.readLine()) != null) {
                    String [] linhaSeparada = linha.split(";");
                    int numeroDaSala = Integer.parseInt(linhaSeparada[0]);
                    int quatidadeAssentos = Integer.parseInt(linhaSeparada[1]);
                    Sala sala = new Sala(numeroDaSala, quatidadeAssentos);
                    listaDeSalas.add(sala);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }


    public List<Sala> getListaDeSalas(){
        return listaDeSalas;
    }
}
