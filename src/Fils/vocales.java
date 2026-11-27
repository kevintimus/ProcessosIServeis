package Fils;

public class vocales {
    private final char[] vocals = {'a', 'e', 'i', 'o', 'u'};
    private int posicio = 0;

    public synchronized boolean escribir(int idFil) throws InterruptedException {
        while (posicio % 2 != idFil && posicio < vocals.length) {
            wait();
        }
        if (posicio >= vocals.length) {
            return false;
        }
        System.out.println(vocals[posicio]);
        posicio++;
        notifyAll();
        return true;
    }

    static class FilVocal extends Thread {
        vocales vocales;
        int id;

        public FilVocal(int idFil, vocales vocals) {
            this.id = idFil;
            this.vocales = vocals;
        }

        @Override
        public void run() {
            try {
                while (vocales.escribir(id));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void leerVocales () throws InterruptedException {
        vocales vocalesCompartidas = new vocales();
        FilVocal fil0 = new FilVocal(0, vocalesCompartidas);
        FilVocal fil1 = new FilVocal(1, vocalesCompartidas);

        fil0.start();
        fil1.start();

        fil0.join();
        fil1.join();


    }
}
