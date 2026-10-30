package Seguretat;
import Sockets.SocketTCPClient;
import Sockets.SocketTCPServer;
import Sockets.SocketUDP;
import Seguretat.SocketSSLServidor;
import Seguretat.SocketSSLClient;


import javax.crypto.*;
import javax.net.ssl.SSLServerSocket;
import java.io.IOException;
import java.net.MulticastSocket;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.sql.*;
import java.util.*;

import static Seguretat.SocketSSLClient.EnviarSocketClienteEx9;
import static Seguretat.SocketSSLServidor.*;

public class MainSeguretat {
    public static void main(String[] args) throws IOException, NoSuchAlgorithmException, InvalidKeySpecException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
        Scanner sc = new Scanner(System.in);
        int opcio;

        do {
            System.out.println("\n========================================");
            System.out.println("     Algorismes criptogràfics");
            System.out.println("========================================");
            System.out.println("1 Server");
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
                    System.out.println("SERVER");
                    System.out.print("Keystore: ");
                    String keyStore = sc.nextLine();
                    System.out.print("Contraseña: ");
                    String contra = sc.nextLine();
                    System.out.print("Puerto: ");
                    int port = sc.nextInt();
                    sc.nextLine();

                    SSLServerSocket ServerSocket = CrearSecreto(keyStore, contra, port);
                    if (ServerSocket != null) {
                        verCipherSuitServer(ServerSocket);
                        rebreDades(ServerSocket);
                    }

                    break;

                case 2:
                    System.out.println("CLIENTE");
                    System.out.print("IP: ");
                    String ip = sc.nextLine();
                    System.out.print("Puerto: ");
                    int port2 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Truststore: ");
                    String trustStore = sc.nextLine();
                    System.out.print("Contraseña: ");
                    String contra2 = sc.nextLine();


                    SocketSSLClient client = new SocketSSLClient(ip, port2, trustStore, contra2);
                    client.verCipherSuitCliente();
                    client.enviarDades();
                    break;

                case 3:
                    System.out.print("Puerto: ");
                    int puertoServer = sc.nextInt();
                    sc.nextLine();

                    RecibirSocketServidorEx9(puertoServer);
                    break;


                case 4:
                    System.out.print("Host: ");
                    String host = sc.nextLine();
                    System.out.print("Puerto: ");
                    int puerto = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Texto: ");
                    String texto = sc.nextLine();

                    EnviarSocketClienteEx9(host, puerto, texto);
                    break;

                case 5:


                    break;

                case 6:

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
                case 14:

                    break;

                default:
                    System.out.println("Opció no vàlida!");
            }
        } while (opcio != 0);
        sc.close();
    }
}
