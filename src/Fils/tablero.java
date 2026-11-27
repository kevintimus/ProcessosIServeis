package Fils;

import java.time.Duration;
import java.time.Instant;

public class tablero {
    static int[][] tableroDeAjedez = new int[6][6];

    static int[] DX = {1, -1, 2, -2, 1, -1, 2, -2};
    static int[] DY = {2, 2, 1, 1, -2, -2, -1, -1};

    public static boolean resoldre(int x, int y, int pas) {
        tableroDeAjedez[x][y] = pas;
        if (pas == 36) {
            return true;
        }

        for  (int i = 0; i < DX.length; i++) {
            int nx = x + DX[i];
            int ny = y + DY[i];

            if (nx < 0 || nx >= 6 || ny < 0 || ny >= 6 || tableroDeAjedez[nx][ny] != 0) {
                continue;
            }

            if (resoldre(nx, ny, pas + 1)) {
                return true;
            }
        }
        tableroDeAjedez[x][y] = 0;
        return false;
    }

    public static void calcularPosis () {
        Instant inicio = Instant.now();
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                for (int a = 0; a < 6; a++) {
                    for (int b = 0; b < 6; b++) {
                        tableroDeAjedez[a][b] = 0;
                    }
                }
                boolean correcto = resoldre(i, j, 1);

                if (correcto) {
                    System.out.println("Donde el caballo empieza " + i + " , " + j);
                    System.out.println("FINAL");

                    for (int y = 0; y < 6; y++) {
                        for (int x = 0; x < 6; x++) {
                            System.out.print(tableroDeAjedez[x][y] + "\t");
                        }
                        System.out.println();
                    }
                } else {
                    System.out.println("NNo hay solución para " + i + " , " + j);
                }

            }
        }

        System.out.println(Duration.between(inicio, Instant.now()).toMillis());

    }
}
