package PruebasExamen1.LastDance;

import PruebasExamen1.PruebasExamen.logs;
import org.apache.commons.net.ftp.FTPClient;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.HexFormat;
import java.util.logging.Level;

import static PruebasExamen1.LastDance.FTPClienteServer.cerrarFTP;
import static PruebasExamen1.LastDance.FTPClienteServer.conectarFTP;

public class server {
    public static void subirClaveFTP () {
        FTPClient ftp = null;
        try {
            ftp = conectarFTP();

            try (FileInputStream in = new FileInputStream("src/PruebasExamen1.LastDance/notario.jks")) {
                boolean ok = ftp.storeFile("/htdocs/notario.jks", in);
                System.out.println("Todo bien?" + ok);
            }

            verificar();
        } catch (IOException e) {
            log.guardarError(Level.SEVERE, e.getMessage(), e);
        } finally {
            cerrarFTP(ftp);
        }


    }

    public static void verificar () {
        try (ServerSocket serverSocket = new ServerSocket(7000)) {
            //serverSocket.setSoTimeout(15000);

            try (Socket cliSocket = serverSocket.accept()) {
                BufferedReader br = new BufferedReader(new InputStreamReader(cliSocket.getInputStream()));

            String mensaje;
            String hash;

            mensaje = br.readLine();
            hash = br.readLine();

            SecretKey clave = MostrarClaves("src/PruebasExamen1.LastDance/notario.jks");

            Cipher c = Cipher.getInstance("AES");
            c.init(Cipher.DECRYPT_MODE, clave);
            byte[] claro = c.doFinal(Base64.getDecoder().decode(mensaje));
            System.out.println(new String(claro, StandardCharsets.UTF_8));

            MessageDigest md = MessageDigest.getInstance("SHA-256");

            byte[] Hashprueba = md.digest(claro);

            String hexHash;

            hexHash = HexFormat.of().formatHex(Hashprueba);

            PrintStream out = new PrintStream(cliSocket.getOutputStream());

            if (hash.equals(hexHash)) {
                System.out.println("Integro");
                out.println("INTEGRO desde el server");

                FTPClient ftp = null;
                try {
                    ftp = conectarFTP();
                    String linea = hexHash + "\n";
                    ftp.appendFile("/htdocs/registro.txt", new ByteArrayInputStream(linea.getBytes(StandardCharsets.UTF_8)));

                } catch (IOException e) {
                    logs.guardarError(Level.SEVERE, e.getMessage(), e);
                } finally {
                    cerrarFTP(ftp);
                }


            } else {
                System.out.println("Alterado");
                out.println("ALTERADO desde el server");
                logs.guardarLogRandom(Level.WARNING, "El archivo a sido alterado");


            }




            }
        } catch (SocketTimeoutException e) {
            log.guardarError(Level.WARNING, "Nadie se conectó en 15 segundos", e);
        } catch (Exception e) {
            log.guardarError(Level.SEVERE, e.getMessage(), e);
        }
    }

        public static SecretKey MostrarClaves(String rutaClave) {
        File f = new File(rutaClave);
        if (!f.isFile()) {
            logs.guardarError(Level.SEVERE, "No existe el keystore: " + rutaClave,
                    new FileNotFoundException(rutaClave));
            return null;
        }
        try (FileInputStream in = new FileInputStream(f)) {
            KeyStore ks = KeyStore.getInstance("PKCS12");
            ks.load(in, "Admin1234".toCharArray());
            return (SecretKey) ks.getKey("A", "Admin1234".toCharArray());
        } catch (Exception e) {
            logs.guardarError(Level.SEVERE, e.getMessage(), e);
            return null;
        }
    }
}
