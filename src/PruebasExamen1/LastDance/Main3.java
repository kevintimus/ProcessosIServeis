package PruebasExamen1.LastDance;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class Main3 {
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
                    server.subirClaveFTP();
                    break;

                case 2:
                    //SERVER
                    cliente.descargardClaveFTP();

                    break;
                case 3:
                    //Cliente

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

