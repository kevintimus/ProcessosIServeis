package Fils;

public class multiplicarEj4 extends Thread {
    int valor = 1;
    String nom;
    ThreadGroup grup;

    public multiplicarEj4(ThreadGroup grup, String nom) {
        super(grup, nom);
        this.grup = grup;
        this.nom = nom;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                break;
            }
            valor = valor * 2;
        }
    }

    public ThreadGroup getGrup () {
        return grup;
    }

    public String getNom () {
        return nom;
    }

    public int getValor () {
        return valor;
    }
}