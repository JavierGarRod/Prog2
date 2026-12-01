package TEMA2.Boletin5.Ej5al6;

import java.util.concurrent.Semaphore;

public class Comensales implements Runnable {
	private int id;
	Semaphore semaforo;
	Semaphore semaforo2;

	public Comensales(int id, Semaphore semaforo, Semaphore semaforo2) {
		super();
		this.id = id;
		this.semaforo = semaforo;
		this.semaforo2 = semaforo2;
	}

	@Override
	public void run() {
		try {
			// Esperar a que haya un plato disponible
			semaforo2.release();
			
			semaforo.acquire();

			System.out.println("Comensal " + id + " está comiendo.");

			Thread.sleep(2000);

			System.out.println("Comensal " + id + " ha terminado de comer.");

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

}
