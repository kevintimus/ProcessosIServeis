package PruebasExamen1.Prueba2;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.net.ssl.SSLServerSocket;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class MainPrueba2 {
    public static void main(String[] args) throws IOException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, BadPaddingException, InvalidKeyException {
        Scanner sc = new Scanner(System.in);
        int opcio;

        SecretKey claveCliente = null;


        do {
            System.out.println("\n========================================");
            System.out.println("     Prueba");
            System.out.println("========================================");
            System.out.print("Tria una opció: ");

            opcio = sc.nextInt();
            sc.nextLine();

            switch (opcio) {
                case 1:
                    System.out.println("Dame el usuario");
                    String usuario = sc.nextLine();
                    System.out.println("Dame la contraseña");
                    String contra = sc.nextLine();
                    usuarioContra.usuarioContra(usuario, contra);
                    break;

                case 2:
                    //SERVER
                    SSLServerSocket serverSocket = serverSSL.serverSSL();
                    serverSSL.rebreDades(serverSocket);
                    break;

                case 3:
                    //Cliente
                    clienteSSL.clienteSSL();
                    clienteSSL.enviarDades();
                    break;

                case 4:

                    break;

                case 5:
                    break;

                default:
                    System.out.println("Adios!");
                    break;
            }
        } while (opcio != 0);
        sc.close();
    }
}