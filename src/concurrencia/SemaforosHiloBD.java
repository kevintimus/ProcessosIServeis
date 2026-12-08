package concurrencia;

import java.sql.SQLException;
import java.util.concurrent.Semaphore;

public class SemaforosHiloBD extends Thread {
    private String NumeroDeLaBase;
    private BD BaseDeDatos;
    private Semaphore semaforo;


    public SemaforosHiloBD(BD baseDeDatos1, String Numero, Semaphore semaforo) throws SQLException {
        this.BaseDeDatos = baseDeDatos1;
        this.NumeroDeLaBase =  Numero;
        this.semaforo = semaforo;
    }

    @Override
    public void run() {
        try {
            semaforo.acquire();
            System.out.println("Después de acquire: " + NumeroDeLaBase + " permisos disponibles: " + semaforo.availablePermits());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        try {
            for (int i = 1; i <= 10; i++) {
                try {
                    BaseDeDatos.conectarseBD("jdbc:mysql://localhost:3306/digibd","root","kevin");
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        } finally{
            semaforo.release();
            System.out.println("Después de release: " + NumeroDeLaBase + " permisos disponibles: " + semaforo.availablePermits());
        }

    }

    public static void Ex6 () throws SQLException, InterruptedException {
        Semaphore semaforo = new Semaphore(1);

        BD baseDeDatos1 = new BD();
        SemaforosHiloBD Hilo1 = new SemaforosHiloBD(baseDeDatos1, "Numero 1", semaforo);
        SemaforosHiloBD Hilo2 = new SemaforosHiloBD(baseDeDatos1, "Numero 2", semaforo);

        Hilo1.start();
        Hilo2.start();

        Hilo1.join();
        Hilo2.join();
    }
}
