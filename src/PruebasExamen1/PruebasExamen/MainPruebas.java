package PruebasExamen1.PruebasExamen;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class MainPruebas {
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
                    server.infinityFreeConServer();
                    break;

                case 2:
                    claveCliente = cliente.infinityFreeConClient();
                    break;

                case 3:
                    server.connecTCPServer();
                    break;

                case 4:
                    if (claveCliente == null) {
                        System.out.println("Primero baja la clave (opción 2)");
                    } else {
                        cliente.connecTCPClient(claveCliente);
                    }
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