package calcolatrice;

import org.springframework.stereotype.Service;

@Service
public class CalcolatriceService {

    public double eseguiEFlitra(double n1, double n2, String operazione) {
        RisultatoCompleto tuttiRisultati = new RisultatoCompleto(n1, n2);

        return switch (operazione.toLowerCase()) {
            case "somma" -> tuttiRisultati.getSomma();
            case "sottrazione" -> tuttiRisultati.getSottrazione();
            case "moltiplicazione" -> tuttiRisultati.getMoltiplicazione();
            case "divisione" -> tuttiRisultati.getDivisione();
            default -> throw new IllegalArgumentException("Operazione non valida");
        };
    }
}