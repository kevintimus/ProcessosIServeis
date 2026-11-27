package PruebasExamen1.Prueba2;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class logsPrueba2 {
    public static Logger logger = Logger.getLogger("FtpApp");

    static {
        try {
            FileHandler fileHandler = new FileHandler("logs.log", 50000, 1, true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
            logger.setLevel(Level.INFO);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void guardarError(Level nivel, String mensaje, Exception e) {
        logger.log(nivel, mensaje, e);
    }
}