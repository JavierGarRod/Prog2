package TEMA2.Boletin5.Ej5al6;

import java.util.concurrent.Semaphore;

public class Cocinero implements Runnable{
	Semaphore semaforo;
	Semaphore semaforo2;
	String nombreHilo;
	
	public Cocinero(Semaphore semaforo, String nombreHilo, Semaphore semaforo2) {
		super();
		this.semaforo = semaforo;
		this.nombreHilo = nombreHilo;
		this.semaforo2 = semaforo2;
	}

	public void cocinar(String nombre) {
		try {
			semaforo2.acquire();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println(nombre+" esta cocinando.");
		
		try {
            Thread.currentThread().sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
		
        System.out.println(nombre + " ha terminado de cocinar.");
        semaforo.release(3);
	}
	
	@Override
	public void run() {
		while(true) {
			this.cocinar(this.nombreHilo);
		}
	}
}
