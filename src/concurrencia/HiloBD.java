package concurrencia;

import java.sql.SQLException;
import java.time.Duration;
import java.time.Instant;

public class HiloBD extends Thread {
    private String NumeroDeLaBase;
    private BD BaseDeDatos;
    private Monitor monitor;


    public HiloBD(BD baseDeDatos1, String Numero, Monitor monitor) throws SQLException {
        this.BaseDeDatos = baseDeDatos1;
        this.NumeroDeLaBase =  Numero;
        this.monitor = monitor;
    }

    @Override
    public void run() {
        monitor.openReading();
        try {
            for (int i = 1; i <= 10; i++) {
                try {
                    System.out.println(NumeroDeLaBase);
                    System.out.println("Vamos por el numero" + i);
                    BaseDeDatos.conectarseBD("jdbc:mysql://localhost:3306/digibd","root","kevin");
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        } finally{
            monitor.closeReading();
        }

    }

    public static void Ex4 () throws SQLException, InterruptedException {
        Monitor monitor = new Monitor();

        BD baseDeDatos1 = new BD();
        HiloBD Hilo1 = new HiloBD(baseDeDatos1, "Numero 1", monitor);
        HiloBD Hilo2 = new HiloBD(baseDeDatos1, "Numero 2", monitor);

        Hilo1.start();
        Hilo2.start();

        Hilo1.join();
        Hilo2.join();
    }
}
