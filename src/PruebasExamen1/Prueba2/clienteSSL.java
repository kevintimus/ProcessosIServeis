package PruebasExamen1.Prueba2;

import PruebasExamen1.PruebasExamen.logs;
import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Scanner;
import java.util.logging.Level;

public class clienteSSL {
    public static SSLSocket clientSocket;


    public static void clienteSSL() throws IOException {
        System.setProperty("javax.net.ssl.trustStore", "src/PruebasExamen1.Prueba2/truststore.jks");
        System.setProperty("javax.net.ssl.trustStorePassword", "Admin1234");

        SSLSocketFactory f = (SSLSocketFactory) SSLSocketFactory.getDefault();
        clientSocket = (SSLSocket) f.createSocket("localhost", 4043);
        clientSocket.startHandshake();


    }

    public static void enviarDades() throws IOException {

        try {
            String usuario;
            String contra;

            Scanner sc = new Scanner(System.in);

            System.out.println(clientSocket.getSession().getCipherSuite());

            PrintStream writer = new PrintStream(clientSocket.getOutputStream());
            BufferedReader br = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));



            System.out.println("Dame el usuario");
            usuario = sc.nextLine();
            writer.println(usuario);

            writer.flush();

            System.out.println("Dame la contaseña");
            contra = sc.nextLine();
            writer.println(contra);

            writer.flush();

            String linia;
            linia = br.readLine();
            System.out.println(linia);

            if ("OK".equals(linia)) {
                clienteUDP();
            }

            clientSocket.close();

        } catch (Exception ex) {
            logs.guardarError(Level.SEVERE, ex.getMessage(), ex);
        }

    }



    public static void clienteUDP () throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException, IOException {
        byte[] clavePublicaEnBytes =  bajarClavePublica();

        if (clavePublicaEnBytes != null) {
            String patata = "patata";

            KeyFactory kf = KeyFactory.getInstance("RSA");
            PublicKey pub = kf.generatePublic(new X509EncodedKeySpec(clavePublicaEnBytes));

            Cipher c = Cipher.getInstance("RSA");
            c.init(Cipher.ENCRYPT_MODE, pub);
            byte[] cifrado = c.doFinal(patata.getBytes(StandardCharsets.UTF_8));


            byte[] data = cifrado;
            InetAddress ip = InetAddress.getByName("localhost");

            DatagramPacket p = new DatagramPacket(data, data.length, ip, 2020);
            try (DatagramSocket s = new DatagramSocket()) {
                s.send(p);
            }


        } else {
            System.out.println("No hay clave publica");
        }

    }

    public static byte[] bajarClavePublica() {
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
                boolean correcto = ftp.retrieveFile("/htdocs/clavePublica.key", out);
                System.out.println("Se ha descargado correctamente?: " + correcto);

                if (correcto) {
                    return out.toByteArray();
                }

                return null;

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

}
