package calcolatrice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CalcolatriceController {

    @Autowired
    private CalcolatriceService calcolatriceService;

    @GetMapping("/calcola")
    public String calcola(
            @RequestParam double n1,
            @RequestParam double n2,
            @RequestParam String operazione) {

        double risultato = calcolatriceService.eseguiEFlitra(n1, n2, operazione);
        return "Hai richiesto " + operazione + ". Il risultato è: " + risultato;
    }
}