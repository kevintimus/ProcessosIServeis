package Fils;

import java.time.Duration;
import java.time.Instant;

public class Crono extends Thread {
    Factorial Numero1;
    Factorial Numero2;
    Instant Inicio;

    public Crono (Factorial Numero1, Factorial Numero2, Instant Inicio) {
        this.Numero1 = Numero1;
        this.Numero2 = Numero2;
        this.Inicio = Inicio;
    }

    @Override
    public void run() {

        try {
            Numero1.join();
            Numero2.join();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        Instant acabao = Instant.now();
        Duration haTardado = Duration.between(Inicio, acabao);

        System.out.println("Ha tardado " + haTardado.toNanos() + " nanos");
    }
}
