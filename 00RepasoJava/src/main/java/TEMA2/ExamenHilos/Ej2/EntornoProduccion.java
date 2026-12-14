package TEMA2.ExamenHilos.Ej2;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class EntornoProduccion extends Thread{
	private String direccion;
	private String ultimaVersionDesplegada;
	Semaphore semaforo;
	
	
	public EntornoProduccion(String direccion, Semaphore semaforo) {
		super();
		this.direccion = direccion;
		this.semaforo = semaforo;
	}
	
	public EntornoProduccion(String direccion, String ultimaVersionDesplegada,
			Semaphore semaforo) {
		super();
		this.direccion = direccion;
		this.ultimaVersionDesplegada = ultimaVersionDesplegada;
		this.semaforo = semaforo;
	}
	
	public EntornoProduccion(String direccion) {
		super();
		this.direccion = direccion;
	}

	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public String getUltimaVersionDesplegada() {
		return ultimaVersionDesplegada;
	}
	public void setUltimaVersionDesplegada(String ultimaVersionDesplegada) {
		this.ultimaVersionDesplegada = ultimaVersionDesplegada;
	}
	
	
	public void desplegar(Despliegue d) {
		try {
			semaforo.acquire();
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
		
		int num=1;
		this.ultimaVersionDesplegada="V"+num++;
		d.setVersion(ultimaVersionDesplegada);
		
        System.out.println("El equipo "+d.getEquipoId() + " ha terminado el despliegue. Versión desplegada: "+ ultimaVersionDesplegada);
        
        System.out.println("---Resumen Apartado 1---");
        System.out.println(ultimaVersionDesplegada+" - "+"Equipo "+d.getEquipoId()+" - "+"inicio: "+d.getFechaHoraDespliegue()+" - "+"fin: "+LocalDateTime.now());
        semaforo.release(1);
	}
	
	
	
	@Override
	public void run() {
		Equipo e=new Equipo();
		Despliegue d=new Despliegue(e,LocalDateTime.now());
		this.desplegar(d);
	}

	
	// Devuelve una duración aleatoria en milisegundos entre minMs y maxMs (ambos incluidos)
    public int generaDuracion(int minMs, int maxMs) {
    	Random random=new Random();
        return minMs + random.nextInt(maxMs - minMs + 1);
    }
}
