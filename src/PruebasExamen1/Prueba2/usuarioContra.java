package PruebasExamen1.Prueba2;

import PruebasExamen1.PruebasExamen.logs;
import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HexFormat;
import java.util.logging.Level;

public class usuarioContra {
    public static void usuarioContra (String nombreUser, String contra) throws NoSuchAlgorithmException {
        String hexHash;
        String hexSalt;

        SecureRandom r = new SecureRandom();
        byte[] salt = new byte[16];
        r.nextBytes(salt);

        MessageDigest md = MessageDigest.getInstance("SHA-512");

        md.update(contra.getBytes(StandardCharsets.UTF_8));
        md.update(salt);

        byte[] hash = md.digest();

        hexHash = HexFormat.of().formatHex(hash);
        hexSalt = HexFormat.of().formatHex(salt);

        String enviar =nombreUser + ":" + hexSalt + ":" + hexHash + "\n";

        conectarsePorFTP(enviar);



    }

    public static void conectarsePorFTP(String enviarAlgo) {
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

                boolean correcto = ftp.appendFile("/htdocs/usuarios.txt", new ByteArrayInputStream(enviarAlgo.getBytes(StandardCharsets.UTF_8)));
                System.out.println("Se ha subido correctamente?: " + correcto);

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
}

