package Fils;

public class ThreadGroupEj4 {
    public static void crearGrupos () throws InterruptedException {
        ThreadGroup grupo = new ThreadGroup("Grupos");

        sumarEj4 suma = new sumarEj4(grupo, "suma");
        multiplicarEj4 multiplica = new multiplicarEj4(grupo, "multiplica");

        suma.start();
        multiplica.start();

        Thread.sleep(3100);

        grupo.interrupt();

        suma.join();
        multiplica.join();

        System.out.println(suma.getValor());
        System.out.println(multiplica.getValor());

    }
}
