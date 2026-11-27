package Fils;

public class Taula {
    boolean[] tenedoresLibres = { true, true, true, true, true};


    public synchronized void agafar(int id) throws InterruptedException {
        int izquierda = id;
        int derecha = (id + 1) % tenedoresLibres.length;

        while (!tenedoresLibres[izquierda] || !tenedoresLibres[derecha]) {
            wait();
        }

        tenedoresLibres[izquierda] = false;
        tenedoresLibres[derecha] = false;
    }

    public synchronized void deixar(int id) {
        int izquierda = id;
        int derecha = (id + 1) % tenedoresLibres.length;

        tenedoresLibres[izquierda] = true;
        tenedoresLibres[derecha] = true;

        notifyAll();
    }

    static class Filosof extends Thread {
        Taula taula;
        int id;

        public Filosof(int idFil, Taula taula) {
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

    public static void QuienComeCalladoComeDosVeces () throws InterruptedException {
        Taula MesaCompartida = new Taula();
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

