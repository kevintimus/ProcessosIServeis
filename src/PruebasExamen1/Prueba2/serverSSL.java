package PruebasExamen1.Prueba2;

import PruebasExamen1.PruebasExamen.logs;
import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;

import javax.crypto.Cipher;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.SSLSocket;
import java.io.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.logging.Level;

public class serverSSL {
    public static SSLSocket cli;

    public static SSLServerSocket  serverSSL() throws IOException {
        System.setProperty("javax.net.ssl.keyStore", "src/PruebasExamen1.Prueba2/f.jks");
        System.setProperty("javax.net.ssl.keyStorePassword", "Admin1234");


        SSLServerSocketFactory f = (SSLServerSocketFactory) SSLServerSocketFactory.getDefault();
        return (SSLServerSocket) f.createServerSocket(4043);
    }

    public static void rebreDades(SSLServerSocket srvSocket) {
        try (SSLSocket client = (SSLSocket) srvSocket.accept()) {
            BufferedReader br = new BufferedReader(new InputStreamReader(client.getInputStream()));

            System.out.println("Cliente conectado: " + client.getInetAddress().getHostAddress());

            System.out.println("Cipher suite negociado: " + client.getSession().getCipherSuite());

            String usuario;
            String contra;

            usuario = br.readLine();
            contra = br.readLine();


            if (usuario == null || contra == null) {
                System.out.println("El cliente se ha ido sin enviar los datos");
                return;
            }

            PrintStream out = new PrintStream(client.getOutputStream());
            if (verificarUsuario(usuario, contra)) {
                PrivateKey clavePrivada = clavesRSA();
                if (clavePrivada == null) {
                    out.println("KO");
                    out.flush();
                    return;
                }

                try (DatagramSocket s = new DatagramSocket(2020)) {
                    s.setSoTimeout(15000);

                    out.println("OK");
                    out.flush();

                    byte[] buf = new byte[1024];

                    DatagramPacket p = new DatagramPacket(buf, buf.length);
                    s.receive(p);

                    Cipher c = Cipher.getInstance("RSA");
                    c.init(Cipher.DECRYPT_MODE, clavePrivada);

                    byte[] recibido = Arrays.copyOfRange(p.getData(), p.getOffset(), p.getOffset() + p.getLength());
                    byte[] descifrado = c.doFinal(recibido);

                    System.out.println(new String(descifrado, StandardCharsets.UTF_8));


                }
            } else {
                out.println("KO");
                out.flush();
            }

        } catch (Exception e) {
            logs.guardarError(Level.SEVERE, e.getMessage(), e);
        }
    }

    public static boolean verificarUsuario(String usuario, String contra) throws NoSuchAlgorithmException {
        String texto = bajarUsuarios();
        if (texto == null) {
            logs.guardarError(Level.SEVERE, texto, null);
            return false;
        }
        for (String linea : texto.split("\n")) {
            linea = linea.trim();
            if (linea.isEmpty()) continue;

            String[] partes = linea.split(":", 3);

            if (partes.length < 3) {
                continue;
            }

            if (!partes[0].equals(usuario)) {
                continue;
            }

            byte[] salt = HexFormat.of().parseHex(partes[1]);

            MessageDigest md = MessageDigest.getInstance("SHA-512");

            md.update(contra.getBytes(StandardCharsets.UTF_8));
            md.update(salt);

            byte[] hash = md.digest();

            String hexHash;

            hexHash = HexFormat.of().formatHex(hash);

            System.out.println("Calculado: " + hexHash);
            System.out.println("Guardado:  " + partes[2]);

            if (hexHash.equals(partes[2])) {
                return true;
            }

        }

        return false;
    }

    public static String bajarUsuarios () {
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

                ByteArrayOutputStream out = new ByteArrayOutputStream();

                boolean correcto = ftp.retrieveFile("/htdocs/usuarios.txt", out);
                System.out.println("Se ha descargado?: " + correcto);

                if  (correcto) {
                    return new String(out.toByteArray(), StandardCharsets.UTF_8);

                } else {
                    return null;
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
        return null;
    }

    public static PrivateKey clavesRSA () throws NoSuchAlgorithmException {
        KeyPairGenerator g = KeyPairGenerator.getInstance("RSA"); g.initialize(2048);
        KeyPair par = g.genKeyPair();
        par.getPublic();
        par.getPrivate();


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

                boolean correcto = ftp.storeFile("/htdocs/clavePublica.key", new ByteArrayInputStream(par.getPublic().getEncoded()));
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




        return par.getPrivate();
    }

}
