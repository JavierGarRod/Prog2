package TEMA2.ExamenHilos.Ej2;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class Equipo extends Thread{
	private String nombre;
	Semaphore semaforo;


	public Equipo(String nombre, Semaphore semaforo) {
		super();
		this.nombre = nombre;
		this.semaforo = semaforo;
	}
	
	public Equipo() {
		super();
	}


	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	
	@Override
	public void run() {
		try {
			System.out.println(this.nombre+" esta copilando su paquete");
			semaforo.acquire();
			Thread.sleep(generaDuracion(200, 500));
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public int generaDuracion(int minMs, int maxMs) {
		Random random=new Random();
        return minMs + random.nextInt(maxMs - minMs + 1);
    }
}
