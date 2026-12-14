package TEMA2.ExamenHilos.Ej2;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class GestionaDespliegues {
    public static void main(String[] args) {
		Semaphore semaforo=new Semaphore(1);
		Semaphore semaforo2=new Semaphore(4);
		GestionaDespliegues gestiona = new GestionaDespliegues();
	    // ===== APARTADO 1 - PRUEBA 1 =====
	    EntornoProduccion produccion1 = new EntornoProduccion("prod.nubesur.es",semaforo);
	    // TODO
	    // ===== APARTADO 2 - PRUEBA 2 =====
	    EntornoProduccion produccion2 = new EntornoProduccion("prod.nubesur.es", semaforo);
	    EntornoPruebas pruebas2 = new EntornoPruebas("test.nubesur.es", 4, semaforo2);
	    // TODO
	    // ===== APARTADO 2 - PRUEBA 3 =====
	    EntornoProduccion produccion3 = new EntornoProduccion("prod.nubesur.es", semaforo);
	    EntornoPruebas pruebas3 = new EntornoPruebas("test.nubesur.es", 10, semaforo2);
	    // TODO
	    // TODO: comentario con la comparación de las Pruebas 2 y 3
	    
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
        Thread h12=new Thread(produccion2);
        h12.start();
        Thread h13=new Thread(pruebas2);
        h13.start();
        Thread h14=new Thread(produccion3);
        h14.start();
        Thread h15=new Thread(pruebas3);
        h15.start();
    }
}
