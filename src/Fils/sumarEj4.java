package Fils;

public class sumarEj4 extends Thread {
    int valor = 0;
    String nom;
    ThreadGroup grup;

    public sumarEj4(ThreadGroup grup, String nom) {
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
            valor = valor + 1;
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
