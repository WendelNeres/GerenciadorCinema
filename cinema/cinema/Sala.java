package cinema;

public class Sala {
    private final int numero;
    private final int capacidadeAssentos;

    public Sala(int numero, int capacidadeAssentos) {
        if (numero <= 0 || capacidadeAssentos <= 0) {
            throw new IllegalArgumentException("Número da sala e capacidade devem ser positivos.");
        }
        this.numero = numero;
        this.capacidadeAssentos = capacidadeAssentos;
    }

    public int getNumero() {
        return numero;
    }

    public int getCapacidadeAssentos() {
        return capacidadeAssentos;
    }

    @Override
    public String toString() {
        return "Sala " + numero + " (" + capacidadeAssentos + " assentos)";
    }
}