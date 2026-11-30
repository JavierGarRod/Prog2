package TEMA2.Boletin5.Ej2;

import java.util.concurrent.Semaphore;

public class GestionaGasolinera {
	public static void main(String[] args) {
		Semaphore semaforo=new Semaphore(3);
		
		Coche c1=new Coche(semaforo, "hilo1");
		Coche c2=new Coche(semaforo, "hilo2");
		Coche c3=new Coche(semaforo, "hilo3");
		Coche c4=new Coche(semaforo, "hilo4");
		Coche c5=new Coche(semaforo, "hilo5");
		Coche c6=new Coche(semaforo, "hilo6");
		Coche c7=new Coche(semaforo, "hilo7");
		Coche c8=new Coche(semaforo, "hilo8");
		
		Thread h1=new Thread(c1);
		h1.start();
		
		Thread h2=new Thread(c2);
		h2.start();
		
		Thread h3=new Thread(c3);
		h3.start();
		
		Thread h4=new Thread(c4);
		h4.start();
		
		Thread h5=new Thread(c5);
		h5.start();
		
		Thread h6=new Thread(c6);
		h6.start();
		
		Thread h7=new Thread(c7);
		h7.start();
		
		Thread h8=new Thread(c8);
		h8.start();
	}
}
