package cinema;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ingresso {
    private static int contadorId = 1;

    private final int id;
    private final int numeroAssento;
    private final double valorPago;
    private final LocalDateTime dataCompra;

    public Ingresso(int numeroAssento, double valorPago) {
        this.id = contadorId++;
        this.numeroAssento = numeroAssento;
        this.valorPago = valorPago;
        this.dataCompra = LocalDateTime.now();
    }

    public int getId() { return id; }
    public int getNumeroAssento() { return numeroAssento; }
    public double getValorPago() { return valorPago; }
    public LocalDateTime getDataCompra() { return dataCompra; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM HH:mm");
        return "Ingresso #" + id + " | Assento " + numeroAssento + " | R$ " + String.format("%.2f", valorPago)
                + " (Compra: " + dataCompra.format(fmt) + ")";
    }
}