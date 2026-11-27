package FTP;

import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;

import java.io.*;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.ThreadMXBean;
import java.net.SocketException;
import java.util.Arrays;
import java.util.Scanner;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Conexion {
    private FTPClient ftp;

    public Conexion() {
        this.ftp = new FTPClient();
    }
    public static Logger logger = Logger.getLogger("FtpApp");


    public void conexion() {
        String host = "ftpupload.net";
        int port = 21;
        String user = "if0_43334734";
        String pass = "xHMBxgWRHqu";

        try {
            ftp.connect(host, port);
            boolean ok = ftp.login(user, pass);
            if (ok) {
                System.out.println("Se ha conectado al servidor");
                System.out.println("El estado és: " + ok);

                System.out.println("Estos son los archivos que hay");
                ftp.enterLocalPassiveMode();
                FTPFile[] todoLosArchivos = ftp.listFiles();
                for (FTPFile nombre : todoLosArchivos) {
                    if (nombre.isDirectory()) {
                        System.out.println("Es un directorio: " + nombre.getName());
                    } else {
                        System.out.println("Es un archivo: " + nombre.getName());
                    }

                }
                System.out.println("Ha acabado");


            } else {
                System.out.println("Error al conectar al servidor");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void desConexion() {
        try {
            if (ftp.isConnected()) {
                ftp.logout();
                ftp.disconnect();
                System.out.println("Se ha desconectado al servidor");
            } else {
                System.out.println("No ha pasado nada");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void verHtdocs () throws IOException {
        System.out.println("Estos son los archivos que hay");
        ftp.enterLocalPassiveMode();
        FTPFile[] todoLosArchivos = ftp.listFiles("/htdocs");
        for (FTPFile nombre : todoLosArchivos) {
            if (nombre.isDirectory()) {
                System.out.println("Es un directorio: " + nombre.getName());
            } else {
                System.out.println("Es un archivo: " + nombre.getName());
            }

        }
        System.out.println("Ha acabado");
    }

    public void leerEx2 () {
        try {
            ftp.enterLocalPassiveMode();
            InputStream ej2 = ftp.retrieveFileStream("/htdocs/prova.txt");

            BufferedReader br = new BufferedReader(new InputStreamReader(ej2));
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }

            System.out.println("Ha acabado");
        } catch (IOException e) {
            guardarError(Level.SEVERE, "Error al leer el archivo", e);
        }
    }

    public void crearFixero () throws IOException {
        Scanner sc = new Scanner(System.in);
        File archivo = new File("archivo.txt");
        try {
            if (archivo.createNewFile()) {
                System.out.println("Archivo creado: " + archivo.getName());
            } else {
                System.out.println("El archivo ya existe.");
            }
        } catch (IOException e) {
            guardarError(Level.SEVERE, "Error al leer al crear el archivo", e);
            e.printStackTrace();
        }

        System.out.println("Que quieres escribir?");

        String contenido = sc.nextLine();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("archivo.txt"))) {
            writer.write(contenido);
        } catch (IOException e) {
            guardarError(Level.SEVERE, "Error al escribir el mensaje", e);

        }

        ftp.enterLocalPassiveMode();

        try (FileInputStream fichero = new FileInputStream("archivoSALTARERROR.txt")) {
            boolean subido = ftp.storeFile("/htdocs/archivo.txt", fichero);
            if (subido) {
                System.out.println("Se ha subido");
            } else {
                System.out.println("Efectivamente no se ha subido");
            }
        } catch (IOException e) {
            guardarError(Level.SEVERE, "Error al subir el archivo", e);
        }
    }

    public void crearFicheroDeLogs () {
        try {
            FileHandler fileHandler = new FileHandler("logs.log", 50000, 1, true);

            fileHandler.setFormatter(new SimpleFormatter());

            logger.addHandler(fileHandler);
            logger.setLevel(Level.INFO);

            logger.info("Se ha clicado el nº6");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void mostrarInfo() {
        ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
        MemoryMXBean memoryMXBean = ManagementFactory.getMemoryMXBean();
        System.out.println("La memoria usada " + memoryMXBean.getHeapMemoryUsage().getUsed());
        System.out.println("Total hilos " +  threadMXBean.getThreadCount());
        for (long todosLosHilos : threadMXBean.getAllThreadIds()) {
            System.out.println("Nomrbe de los hilos " + threadMXBean.getThreadInfo(todosLosHilos).getThreadName());
            System.out.println("El estado de los hilos " + threadMXBean.getThreadInfo(todosLosHilos).getThreadState());
        }
    }

    public void guardarError(Level nivel, String mensaje, Exception e) {
        logger.log(nivel, mensaje, e);
    }

    }
