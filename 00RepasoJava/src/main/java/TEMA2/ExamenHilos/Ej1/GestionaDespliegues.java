package TEMA2.ExamenHilos.Ej1;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class GestionaDespliegues {
	private final Random random = new Random();
    public static void main(String[] args) {
    	Semaphore semaforo=new Semaphore(1);
    	EntornoProduccion produccion1 = new EntornoProduccion("prod.nubesur.es", semaforo);
    	
        Equipo e1=new Equipo("E01", semaforo);
        Equipo e2=new Equipo("E02", semaforo);
        Equipo e3=new Equipo("E03", semaforo);
        Equipo e4=new Equipo("E04", semaforo);
        Equipo e5=new Equipo("E05", semaforo);
        Equipo e6=new Equipo("E06", semaforo);
        Equipo e7=new Equipo("E07", semaforo);
        Equipo e8=new Equipo("E08", semaforo);
        Equipo e9=new Equipo("E09", semaforo);
        Equipo e10=new Equipo("E10", semaforo);
        
        Thread h2=new Thread(e1);
        h2.start();
        Thread h3=new Thread(e2);
        h3.start();
        Thread h4=new Thread(e3);
        h4.start();
        Thread h5=new Thread(e4);
        h5.start();
        Thread h6=new Thread(e5);
        h6.start();
        Thread h7=new Thread(e6);
        h7.start();
        Thread h8=new Thread(e7);
        h8.start();
        Thread h9=new Thread(e8);
        h9.start();
        Thread h10=new Thread(e9);
        h10.start();
        Thread h11=new Thread(e10);
        h11.start();
        
        Thread h1=new Thread(produccion1);
        h1.start();
        // TODO
    }
    
    // Devuelve una duración aleatoria en milisegundos entre minMs y maxMs (ambos incluidos)
    public int generaDuracion(int minMs, int maxMs) {
        return minMs + random.nextInt(maxMs - minMs + 1);
    }
}
