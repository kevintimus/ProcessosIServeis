package concurrencia;

import java.time.Duration;
import java.time.Instant;
import java.util.Objects;

public class accederMonitorLectura extends Thread {
    String nombreHilo;
    Monitor monitor;

    public accederMonitorLectura (String nombreHilo, Monitor monitor) {
        this.nombreHilo = nombreHilo;
        this.monitor = monitor;
    }

    @Override
    public void run() {
        for (int i = 0;i < 3; i++ ) {
            monitor.openReading();
            System.out.println(nombreHilo + " Esta abierta la de leer");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(nombreHilo + " Esta cerrada la de leer");

            monitor.closeReading();

            if (Objects.equals(nombreHilo, "Numero2")) {
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            monitor.openWriting();
            System.out.println(nombreHilo + " Esta abierta la de escribir");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(nombreHilo + " Esta cerrada la de escribir");

            monitor.closeWriting();
        }
    }

    public static void Ex1 () throws InterruptedException {
        Monitor monitor = new Monitor();

        accederMonitorLectura Numero1 = new accederMonitorLectura("Numero1", monitor);
        accederMonitorLectura Numero2 = new accederMonitorLectura("Numero2", monitor);

        Numero1.start();
        Numero2.start();

        Numero1.join();
        Numero2.join();
    }
}

