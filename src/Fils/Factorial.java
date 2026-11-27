
package Fils;

import java.time.Instant;

public class Factorial extends Thread {
    int numeroHilo;
    int resultado;

    public Factorial(int numeroHilo) {
        this.numeroHilo = numeroHilo;
        this.resultado = 1;
    }

    @Override
    public void run() {
        for (int i = 2; i <= numeroHilo; i++) {
            resultado *= i;
        }
    }

    public int getResultat() {
        return resultado;
    }

    public static void iniciarFils() throws InterruptedException {
        Factorial factorial5 = new Factorial(5);
        Factorial factorial10 = new Factorial(10);

        Instant inicio = Instant.now();
        Crono CronoMetroFactoriales = new Crono(factorial5, factorial10, inicio);

        factorial5.start();
        factorial10.start();

        CronoMetroFactoriales.start();


        factorial5.join();
        factorial10.join();

        CronoMetroFactoriales.join();

        int factorialesJuntos = factorial5.getResultat() + factorial10.getResultat();

        System.out.println(factorial5.getResultat());
        System.out.println(factorial10.getResultat());

        System.out.println(factorialesJuntos);
    }
}
