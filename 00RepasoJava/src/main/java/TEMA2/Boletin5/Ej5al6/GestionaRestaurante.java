package TEMA2.Boletin5.Ej5al6;

import java.util.concurrent.Semaphore;

public class GestionaRestaurante {
	public static void main(String[] args) {
		Semaphore semaforo=new Semaphore(0);
		Semaphore semaforo2=new Semaphore(0);
		
		Cocinero cocinero = new Cocinero(semaforo, "Cocinero (Pepe)", semaforo2);

        Comensales c1 = new Comensales(1, semaforo, semaforo2);
        Comensales c2 = new Comensales(2, semaforo, semaforo2);
        Comensales c3 = new Comensales(3, semaforo, semaforo2);

        Thread h1=new Thread(cocinero);
        h1.start();

        Thread h2=new Thread(c1);
        h2.start();
        Thread h3=new Thread(c2);
        h3.start();
        Thread h4=new Thread(c3);
        h4.start();	
	}

}
