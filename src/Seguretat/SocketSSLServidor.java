package Seguretat;

import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.SSLSocket;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Scanner;

public class SocketSSLServidor {
    public static SSLServerSocket CrearSecreto (String keyStore, String contr, int port) {
        System.setProperty("javax.net.ssl.keyStore" , keyStore);
        System.setProperty("javax.net.ssl.keyStorePassword", contr);
        SSLServerSocket srvSocket = null;

        try {
            SSLServerSocketFactory factory = (SSLServerSocketFactory) SSLServerSocketFactory.getDefault();
            srvSocket = (SSLServerSocket) factory.createServerSocket(port);

        } catch (Exception ex) {
            System.out.println("Error en la comunicación");
        }
        return srvSocket;
    }

    public static void rebreDades(SSLServerSocket srvSocket) {
        try (SSLSocket client = (SSLSocket) srvSocket.accept()) {
            BufferedReader br = new BufferedReader(new InputStreamReader(client.getInputStream()));

            System.out.println("Cliente conectado: " + client.getInetAddress().getHostAddress());

            System.out.println("Cipher suite negociado: " + client.getSession().getCipherSuite());

            String linia;
            while ((linia = br.readLine()) != null) {
                System.out.println("Lo que ha llegado: " + linia);
            }
            System.out.println("El cliente se ha ido");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void verCipherSuitServer(SSLServerSocket srvSocket) {
        System.out.println(Arrays.toString(srvSocket.getEnabledCipherSuites()));

    }

    public static void RecibirSocketServidorEx9 (int port) throws IOException {
        try (ServerSocketChannel server = ServerSocketChannel.open()) {
            server.bind(new InetSocketAddress(port));
            System.out.println("Esperando al cliente");

            try (SocketChannel canal = server.accept()) {
                ByteBuffer buffer = ByteBuffer.allocate(1024);
                int llegits = canal.read(buffer);
                buffer.flip();

                String info = new String(buffer.array(), 0, llegits, StandardCharsets.UTF_8);
                System.out.println("Esto ha dicho el cliente: " +  info);

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

