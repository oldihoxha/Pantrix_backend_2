package com.example.Pantrix2;
import java.time.LocalDate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;


    @RestController
    public class Produkt2Controller {


        @GetMapping("/products2")

        public List<Produkt2> getProdukte2() {
            return List.of(
                    new Produkt2("Milch", LocalDate.of(2025, 10, 20)),
                    new Produkt2("Pita Brot Rewe Feiner Welt", LocalDate.of(2025, 10, 25)),
                    new Produkt2("Wudy Bratwurst", LocalDate.of(2025, 11, 5))
            );
        }
    }



