package concurrencia;

import java.util.concurrent.Semaphore;

public class TaulaConSemaforos {
    Semaphore[] tenedores;
    Semaphore extra;

    public TaulaConSemaforos(int n) {
        tenedores = new Semaphore[n];

        extra = new Semaphore(1, true);

        for (int i = 0; i < n; i++) {
            tenedores[i] = new Semaphore(1, true);
        }
    }

    public void agafar(int id) throws InterruptedException {
        extra.acquire();

        int izquierda = id;
        int derecha = (id + 1) % tenedores.length;

        tenedores[izquierda].acquire();
        tenedores[derecha].acquire();

        extra.release();

    }

    public void deixar(int id) {
        int izquierda = id;
        int derecha = (id + 1) % tenedores.length;

        tenedores[izquierda].release();
        tenedores[derecha].release();

    }

    static class Filosof extends Thread {
        TaulaConSemaforos taula;
        int id;

        public Filosof(int idFil, TaulaConSemaforos taula) {
            this.id = idFil;
            this.taula = taula;
        }

        @Override
        public void run() {
           for (int i = 1; i <= 3; i++) {
               System.out.println("El filosofo " + id + " esta pensando que hacer");
               try {
                   Thread.sleep((long) (Math.random() * 1000));


                   taula.agafar(id);


                   System.out.println("El filosofo " + id + " esta comiendo no molestes");
                   Thread.sleep((long) (Math.random() * 1000));

                   System.out.println("El filosofo " + id + " ha acabado de comer el plato nº " + i);

                   taula.deixar(id);
               } catch (Exception e) {
                   System.out.println(e);
               }
           }
        }
    }

    public static void QuienComeCalladoComeDosVecesConSemaforos () throws InterruptedException {
        TaulaConSemaforos MesaCompartida = new TaulaConSemaforos(5);
        Filosof Filosofo1 = new Filosof(0, MesaCompartida);
        Filosof Filosofo2 = new Filosof(1, MesaCompartida);
        Filosof Filosofo3 = new Filosof(2, MesaCompartida);
        Filosof Filosofo4 = new Filosof(3, MesaCompartida);
        Filosof Filosofo5 = new Filosof(4, MesaCompartida);


        Filosofo1.start();
        Filosofo2.start();
        Filosofo3.start();
        Filosofo4.start();
        Filosofo5.start();

        Filosofo1.join();
        Filosofo2.join();
        Filosofo3.join();
        Filosofo4.join();
        Filosofo5.join();


    }
}

