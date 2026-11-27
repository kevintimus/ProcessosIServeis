package FTP;

import Seguretat.SocketSSLClient;

import org.apache.commons.net.ftp.FTPClient;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.net.ssl.SSLServerSocket;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Scanner;

import static Seguretat.SocketSSLClient.EnviarSocketClienteEx9;
import static Seguretat.SocketSSLServidor.*;
import static Seguretat.SocketSSLServidor.RecibirSocketServidorEx9;

public class MainFTP {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int opcio;

        Conexion conexion = new Conexion();


        do {
            System.out.println("\n========================================");
            System.out.println("     Algorismes criptogràfics");
            System.out.println("========================================");
            System.out.println("1 Connexion");
            System.out.println("2 Cliente");
            System.out.println("3 ");
            System.out.println("4 Enviar Socket Cliente");
            System.out.println("5 ");
            System.out.println("6 ");
            System.out.println("7 ");
            System.out.println("8 ");
            System.out.println("9 ");
            System.out.println("10 ");
            System.out.println("11 ");
            System.out.println("12");
            System.out.println("13");
            System.out.println("0. Sortir");
            System.out.println("========================================");
            System.out.print("Tria una opció: ");

            opcio = sc.nextInt();
            sc.nextLine();

            switch (opcio) {
                case 1:
                    conexion.conexion();
                    break;

                case 2:
                    conexion.desConexion();
                    break;

                case 3:
                    conexion.verHtdocs();
                    break;

                case 4:
                    conexion.leerEx2();
                    break;

                case 5:
                    conexion.crearFixero();
                    break;

                case 6:
                    conexion.crearFicheroDeLogs();
                    break;

                case 7:
                    conexion.mostrarInfo();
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

