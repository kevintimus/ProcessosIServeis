package concurrencia;

import FTP.Conexion;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Scanner;

public class ConcurrenciaMain {
    public static void main(String[] args) throws IOException, InterruptedException, SQLException {
        Scanner sc = new Scanner(System.in);
        int opcio;


        do {
            System.out.println("\n========================================");
            System.out.println("     Algorismes criptogràfics");
            System.out.println("========================================");
            System.out.println("0. Sortir");
            System.out.println("========================================");
            System.out.print("Tria una opció: ");

            opcio = sc.nextInt();
            sc.nextLine();

            switch (opcio) {
                case 1:
                    accederMonitorLectura.Ex1();

                    break;

                case 2:
                    BD numero1 = new BD();
                    numero1.conectarseBD("jdbc:mysql://localhost:3306/digibd","root","kevin");

                    break;

                case 3:
                    HiloBD.Ex4();
                    break;

                case 4:
                    SemaforosHiloBD.Ex6();
                    break;

                case 5:
                    TaulaConSemaforos.QuienComeCalladoComeDosVecesConSemaforos();
                    break;

                case 6:
                    accederMonitorLecturaEj8.Ej8();
                    break;

                case 7:

                    break;
                case 8:

                    break;
                case 9:

                    break;
                case 10:

                    break;
                case 11:

                    break;
                case 12:

                    break;
                case 13:

                    break;

                default:
                    System.out.println("Opció no vàlida!");
            }
        } while (opcio != 0);
        sc.close();
    }
}

