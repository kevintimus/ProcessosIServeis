package concurrencia;

import java.util.Objects;

public class accederMonitorLecturaEj8 extends Thread {
    String nombreHilo;
    MonitorEj8 monitor;

    public accederMonitorLecturaEj8(String nombreHilo, MonitorEj8 monitor) {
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

    public static void Ej8 () throws InterruptedException {
        MonitorEj8 monitor = new MonitorEj8();

        accederMonitorLecturaEj8 Numero1 = new accederMonitorLecturaEj8("Numero1", monitor);
        accederMonitorLecturaEj8 Numero2 = new accederMonitorLecturaEj8("Numero2", monitor);

        Numero1.start();
        Numero2.start();

        Numero1.join();
        Numero2.join();
    }
}

