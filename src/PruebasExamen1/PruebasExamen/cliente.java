package PruebasExamen1.PruebasExamen;

import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;

import javax.crypto.*;
import java.io.*;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.util.Base64;
import java.util.Objects;
import java.util.Scanner;
import java.util.logging.Level;

public class cliente {

    private static final String ALIAS = "A";
    private static final String PASS = "Admin1234";

    public static SecretKey infinityFreeConClient() throws IOException {
        FTPClient ftp = new FTPClient();
        String host = "ftpupload.net";
        int port = 21;
        String user = "if0_43334734";
        String pass = "xHMBxgWRHqu";

        try {
            ftp.connect(host, port);
            ftp.enterLocalPassiveMode();

            boolean ok = ftp.login(user, pass);
            if (ok) {
                System.out.println("Se ha conectado al servidor");
                System.out.println("El estado és: " + ok);

                ftp.setFileType(FTP.BINARY_FILE_TYPE);

                try (OutputStream outputStream = new FileOutputStream("src/PruebasExamen1.PruebasExamen/local.jks")) {
                    boolean exit = ftp.retrieveFile("/htdocs/f.jks", outputStream);

                    if (exit) {
                        System.out.println("Fitxer descarregat correctament.");
                    } else {
                        System.out.println("No s'ha pogut descarregar. Codi FTP: " + ftp.getReplyCode());
                    }
                }

                SecretKey claveSecreta = MostrarClaves("src/PruebasExamen1.PruebasExamen/local.jks");
                return claveSecreta;

            } else {
                System.out.println("Error al conectar al servidor");
            }
        }catch (IOException e){
            System.out.println("Ha saltado un error" +  e.getMessage());
            logs.guardarError(Level.SEVERE, e.getMessage(), e);

        } finally {
            try {
                if (ftp.isConnected()) {
                    ftp.logout();
                    ftp.disconnect();
                }
            } catch (IOException e) {
                logs.guardarError(Level.SEVERE, e.getMessage(), e);
            }
        }
        return null;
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
            ks.load(in, PASS.toCharArray());
            return (SecretKey) ks.getKey(ALIAS, PASS.toCharArray());
        } catch (Exception e) {
            logs.guardarError(Level.SEVERE, e.getMessage(), e);
            return null;
        }
    }

    public static void connecTCPClient(SecretKey claveCliente) {
        try (Socket s = new Socket(InetAddress.getByName("localhost"), 6767)) {
            Cipher c = Cipher.getInstance(claveCliente.getAlgorithm());
            c.init(Cipher.ENCRYPT_MODE, claveCliente);

            Scanner sc = new Scanner(System.in);
            PrintStream writer = new PrintStream(s.getOutputStream());

            String message;
            do {
                System.out.println("Dame el mensaje");
                message = sc.nextLine();

                byte[] cifrado = c.doFinal(message.getBytes(StandardCharsets.UTF_8));
                String textoCifrado = Base64.getEncoder().encodeToString(cifrado);

                writer.println(textoCifrado);
                writer.flush();
            } while (!Objects.equals(message, "/"));

        } catch (Exception e) {
            logs.guardarError(Level.SEVERE, e.getMessage(), e);
        }
    }
}
