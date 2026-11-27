package PruebasExamen1.LastDance;

import org.apache.commons.net.ftp.FTPClient;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import java.io.*;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Scanner;
import java.util.logging.Level;

import static PruebasExamen1.LastDance.FTPClienteServer.cerrarFTP;
import static PruebasExamen1.LastDance.FTPClienteServer.conectarFTP;

public class cliente {
    public static void descargardClaveFTP () {
        FTPClient ftp = null;
        try {
            Scanner sc = new Scanner(System.in);

            SecretKey claveSecreta;
            ftp = conectarFTP();

            try (OutputStream os = new FileOutputStream("src/PruebasExamen1.LastDance/notarioCliente.jks")) {
                ftp.retrieveFile("/htdocs/notario.jks", os);
            }

            try (FileInputStream in = new FileInputStream("src/PruebasExamen1.LastDance/notarioCliente.jks")) {
                KeyStore ks = KeyStore.getInstance("PKCS12");
                ks.load(in, "Admin1234".toCharArray());
                claveSecreta = (SecretKey) ks.getKey("A", "Admin1234".toCharArray());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

            try {
                Cipher c = Cipher.getInstance("AES");
                c.init(Cipher.ENCRYPT_MODE, claveSecreta);

                System.out.println("Escribe el mensaje");
                String mensaje = sc.nextLine();

                MessageDigest md = MessageDigest.getInstance("SHA-256");

                md.update(mensaje.getBytes(StandardCharsets.UTF_8));

                byte[] hash = md.digest();

                String hexHash;

                hexHash = HexFormat.of().formatHex(hash);
                System.out.println("HexHash" + hexHash);


                String txt = Base64.getEncoder().encodeToString(c.doFinal(mensaje.getBytes(StandardCharsets.UTF_8)));

                enviarTCPCliente(txt, hexHash);

            } catch (Exception e) {
                throw new RuntimeException(e);
            }




        } catch (IOException e) {
            log.guardarError(Level.SEVERE, e.getMessage(), e);
        } finally {
            cerrarFTP(ftp);
        }
    }

    public static void enviarTCPCliente (String mensaje, String hash) {
        try (Socket s = new Socket(InetAddress.getByName("localhost"), 7000)) {
            PrintStream writer = new PrintStream(s.getOutputStream());
            BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));

            writer.println(mensaje);

            writer.flush();

            writer.println(hash);

            writer.flush();

            String linia;
            linia = br.readLine();
            System.out.println(linia);

            mostrarRegistro();

        } catch (IOException e) {
           log.guardarError(Level.SEVERE, e.getMessage(), e);
       }
    }

    public static void mostrarRegistro () {
        FTPClient ftp = null;
        try {
            ftp = conectarFTP();

            try (OutputStream os = new FileOutputStream("src/PruebasExamen1.LastDance/registro.txt")) {
                ftp.retrieveFile("/htdocs/registro.txt", os);
            }

            String nombreFichero = "src/PruebasExamen1.LastDance/registro.txt";
            try (BufferedReader br = new BufferedReader(
                    new FileReader(nombreFichero, StandardCharsets.UTF_8))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    System.out.println(linea);
                }
            } catch (IOException e) {
                System.err.println("Error al leer el fichero: " + e.getMessage());
            }


        } catch (IOException e) {
            log.guardarError(Level.SEVERE, e.getMessage(), e);
        } finally {
            cerrarFTP(ftp);
        }
    }
}
