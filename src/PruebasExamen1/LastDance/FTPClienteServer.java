package PruebasExamen1.LastDance;

import PruebasExamen1.PruebasExamen.logs;
import org.apache.commons.net.ftp.FTPClient;

import java.io.IOException;
import java.util.logging.Level;

import org.apache.commons.net.ftp.FTP;




public class FTPClienteServer {

    static String USER = "if0_43334734";
    static String PASS = "xHMBxgWRHqu";

    static FTPClient conectarFTP() throws IOException {
        FTPClient ftp = new FTPClient();
        ftp.connect("ftpupload.net", 21);
        if (!ftp.login(USER, PASS)) {
            ftp.disconnect();
            throw new IOException("Login FTP fallido");
        }
        ftp.enterLocalPassiveMode();
        ftp.setFileType(FTP.BINARY_FILE_TYPE);
        return ftp;
    }

    static void cerrarFTP(FTPClient ftp) {
        try {
            if (ftp != null && ftp.isConnected()) {
                ftp.logout();
                ftp.disconnect();
            }
        } catch (IOException e) {
            logs.guardarError(Level.SEVERE, e.getMessage(), e);
        }
    }
}
