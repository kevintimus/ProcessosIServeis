package Fils;


import java.io.IOException;
import java.util.Scanner;

public class FilsMain {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner sc = new Scanner(System.in);
        int opcio;


        do {
            System.out.println("\n========================================");
            System.out.println("     Algorismes criptogràfics");
            System.out.println("========================================");
            System.out.println("1 ");
            System.out.println("2 ");
            System.out.println("3 ");
            System.out.println("4 ");
            System.out.println("5 ");
            System.out.println("6 ");
            System.out.println("7 ");
            System.out.println("8 ");
            System.out.println("9 ");
            System.out.println("0. Sortir");
            System.out.println("========================================");
            System.out.print("Tria una opció: ");

            opcio = sc.nextInt();
            sc.nextLine();

            switch (opcio) {
                case 1:
                    System.out.println("Buscar factorial de 5 y 10 y sumarlos");
                    Factorial.iniciarFils();

                    break;

                case 2:
                    ThreadGroupEj4.crearGrupos();

                    break;

                case 3:
                    vocales.leerVocales();
                    break;

                case 4:
                    Taula.QuienComeCalladoComeDosVeces();

                    break;
                case 5:
                    SocketTCPClient socketCliente = new SocketTCPClient(5000, 6767);
                    socketCliente.enviarMissatgeTCPClient("localhost");

                    break;

                case 6:
                    SocketTCPServer socketTCPServer = new SocketTCPServer(6767, 5000);
                    socketTCPServer.rebreMissatgeTCPServer();

                    break;

                case 7:
                    tablero.calcularPosis();
                    break;
                case 8:

                    Caballo.ASaltarCaballos();
                    break;
                case 9:

                    break;

                default:
                    System.out.println("Opció no vàlida!");
            }
        } while (opcio != 0);
        sc.close();
    }
}
