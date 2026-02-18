package calcolatrice;

public class RisultatoCompleto {
    private final double somma;
    private final double sottrazione;
    private final double moltiplicazione;
    private final double divisione;

    public RisultatoCompleto(double n1, double n2) {
        this.somma = n1 + n2;
        this.sottrazione = n1 - n2;
        this.moltiplicazione = n1 * n2;
        this.divisione = (n2 != 0) ? (n1 / n2) : Double.NaN;
    }

    public double getSomma() { return somma; }
    public double getSottrazione() { return sottrazione; }
    public double getMoltiplicazione() { return moltiplicazione; }
    public double getDivisione() { return divisione; }
}