package TEMA2.ExamenHilos.Ej2;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class EntornoPruebas extends Thread{
	private String direccion;
	private int capacidad;
	Semaphore semaforo2;
	
	
	public EntornoPruebas(String direccion, int capacidad) {
		super();
		this.direccion = direccion;
		this.capacidad = capacidad;
	}

	public EntornoPruebas(String direccion, int capacidad, Semaphore semaforo2) {
		super();
		this.direccion = direccion;
		this.capacidad = capacidad;
		this.semaforo2 = semaforo2;
	}



	public void desplegar(Despliegue d) {
		try {
			semaforo2.acquire();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println(d.getEquipoId()+" está en despliegue.");
		
		try {
            Thread.currentThread().sleep(generaDuracion(500, 1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
		
        System.out.println("El equipo "+d.getEquipoId() + " ha terminado el despliegue.");
        
        System.out.println("---Resumen Apartado 2---");
        System.out.println("Equipo "+d.getEquipoId()+" - ");
        semaforo2.release(1);
	}

	@Override
	public void run() {
		Equipo e=new Equipo();
		Despliegue d=new Despliegue(e,LocalDateTime.now());
		this.desplegar(d);
	}
	
	Random random=new Random();
	// Devuelve una duración aleatoria en milisegundos entre minMs y maxMs (ambos incluidos)
    public int generaDuracion(int minMs, int maxMs) {
        return minMs + random.nextInt(maxMs - minMs + 1);
    }
}
