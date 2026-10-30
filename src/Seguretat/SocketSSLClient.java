package Seguretat;

import Sockets.SocketTCPClient;

import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import java.io.IOException;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SocketSSLClient {

    public SSLSocket clientSocket;

    public SocketSSLClient(String ip, int port, String trustStore, String contra) throws IOException {
        System.setProperty("javax.net.ssl.trustStore", trustStore);
        System.setProperty("javax.net.ssl.trustStorePassword", contra);

        SSLSocketFactory factory = (SSLSocketFactory) SSLSocketFactory.getDefault();
        this.clientSocket = (SSLSocket) factory.createSocket(ip, port);

        clientSocket.startHandshake();
    }

    public void enviarDades() throws IOException {

        try {
            String message;

            Scanner sc = new Scanner(System.in);

            System.out.println(clientSocket.getSession().getCipherSuite());

            PrintStream writer = new PrintStream(clientSocket.getOutputStream());

            do {
                System.out.println("Dame el mensaje");
                message = sc.nextLine();

                writer.println(message);
                writer.flush();

            } while (!Objects.equals(message, "/"));

            writer.flush();
            clientSocket.close();

        } catch (IOException ex) {
            Logger.getLogger(SocketTCPClient.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public void verCipherSuitCliente() {
        System.out.println(Arrays.toString(clientSocket.getEnabledCipherSuites()));

    }

    public static void EnviarSocketClienteEx9 (String host, int port, String text) {
        try (SocketChannel canal = SocketChannel.open(new InetSocketAddress(host, port))) {
            ByteBuffer buffer = ByteBuffer.wrap(text.getBytes(StandardCharsets.UTF_8));
            while (buffer.hasRemaining()) {
                canal.write(buffer);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
