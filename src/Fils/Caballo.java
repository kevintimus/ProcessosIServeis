package Fils;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

public class Caballo extends Thread {
    static int Numero = 6;
    static int[] DX = {1, -1, 2, -2, 1, -1, 2, -2};
    static int[] DY = {2, 2, 1, 1, -2, -2, -1, -1};

    int x;
    int y;
    int[][] tablero;
    boolean acabado;

    public Caballo(int x, int y) {
        this.x = x;
        this.y = y;
        tablero = new int[Numero][Numero];
    }

    @Override
    public void run() {
        acabado = resoldre(x, y, 1);
    }

    boolean resoldre(int x, int y, int pas) {
        this.tablero[x][y] = pas;
        if (pas == 36) {
            return true;
        }

        for  (int i = 0; i < DX.length; i++) {
            int nx = x + DX[i];
            int ny = y + DY[i];

            if (nx < 0 || nx >= 6 || ny < 0 || ny >= 6 || this.tablero[nx][ny] != 0) {
                continue;
            }

            if (resoldre(nx, ny, pas + 1)) {
                return true;
            }
        }
        this.tablero[x][y] = 0;
        return false;
    }

    public static void ASaltarCaballos() throws InterruptedException {
        Instant inicio = Instant.now();
        ArrayList<Caballo> caballos = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                Caballo caballo = new Caballo(i, j);
                caballos.add(caballo);
            }
        }
        for (Caballo c : caballos) {
            c.start();
        }

        for (Caballo c : caballos) {
            c.join();
        }

        for (Caballo c : caballos) {
            if (c.acabado) {
                System.out.println("Donde el caballo empieza " + c.x + " , " + c.y);
                System.out.println("FINAL");

                for (int y = 0; y < 6; y++) {
                    for (int x = 0; x < 6; x++) {
                        System.out.print(c.tablero[x][y] + "\t");
                    }
                    System.out.println();
                }
            }
        }

        System.out.println(Duration.between(inicio, Instant.now()).toMillis());
    }

}
