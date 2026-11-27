package PruebasExamen1.PruebasExamen;

import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTP;

import javax.crypto.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Scanner;
import java.util.logging.Level;

public class server {
    public static void infinityFreeConServer() throws IOException {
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
                try (FileInputStream in = new FileInputStream("src/PruebasExamen1.PruebasExamen/f.jks")) {
                    boolean correcto = ftp.storeFile("/htdocs/f.jks", in);
                    System.out.println("Se ha subido correctamente?: " + correcto);
                }

            } else {
                System.out.println("Error al conectar al servidor");
            }
        }catch (IOException e){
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
    }

    public static void connecTCPServer() {
        SecretKey claveSecretaServer = cliente.MostrarClaves("src/PruebasExamen1.PruebasExamen/f.jks");
        if (claveSecretaServer == null) {
            return;
        }

        try (ServerSocket serverSocket = new ServerSocket(6767);
             Socket cliSocket = serverSocket.accept();
             Scanner reader = new Scanner(cliSocket.getInputStream())) {

            Cipher c = Cipher.getInstance(claveSecretaServer.getAlgorithm());
            c.init(Cipher.DECRYPT_MODE, claveSecretaServer);

            while (reader.hasNextLine()) {
                byte[] bytes = Base64.getDecoder().decode(reader.nextLine());
                System.out.println("El cliente dice " + new String(c.doFinal(bytes), StandardCharsets.UTF_8));
            }
        } catch (Exception e) {
            logs.guardarError(Level.SEVERE, e.getMessage(), e);
        }
    }
}
