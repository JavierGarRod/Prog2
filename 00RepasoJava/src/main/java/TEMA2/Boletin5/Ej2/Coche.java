package TEMA2.Boletin5.Ej2;

import java.util.concurrent.Semaphore;

public class Coche implements Runnable{
	Semaphore semaforo;
	String nombreHilo;


	public Coche(Semaphore semaforo, String nombreHilo) {
		super();
		this.semaforo = semaforo;
		this.nombreHilo = nombreHilo;
	}
	
	public void repostar(String coche) {
		System.out.println(coche+" esta repostando.");
		
		try {
            Thread.currentThread().sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
		
        System.out.println(coche + " ha terminado de repostar.");
	}

	@Override
	public void run() {
        try {
        	semaforo.acquire();
        } catch(InterruptedException e) {
            e.printStackTrace();
            Thread.currentThread().interrupt();
        }
        
        this.repostar(this.nombreHilo);
        semaforo.release();
	}
}
