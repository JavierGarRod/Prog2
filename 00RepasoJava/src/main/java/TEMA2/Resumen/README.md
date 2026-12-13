# UD2. PROGRAMACIÓN MULTIHILO -- JAVA

Apuntes y chuleta de estudio para **Programación de Servicios y
Procesos**. Incluye explicaciones, código Java comentado y preguntas
típicas de examen.

------------------------------------------------------------------------

## 1. ¿Qué es la programación multihilo?

La programación multihilo (*multithreading*) permite ejecutar varias
tareas dentro de un mismo proceso.

### Proceso

Un proceso es un programa que está en ejecución.

-   Tiene su propio espacio de memoria.
-   Puede contener uno o varios hilos.
-   Es una entidad más pesada que un hilo.
-   Se comunica con otros procesos mediante mecanismos de comunicación
    entre procesos.

### Hilo (Thread)

Un hilo es una unidad de ejecución dentro de un proceso.

-   Comparte la memoria del proceso con los demás hilos.
-   Cada hilo tiene su propia pila, contador de programa y registros.
-   Es más ligero que un proceso.
-   Puede provocar problemas de concurrencia al compartir datos.

**Ejemplo:** en un editor de texto puede haber un hilo para escribir,
otro para corregir la ortografía y otro para guardar automáticamente.

### Diferencia entre proceso e hilo

  -----------------------------------------------------------------------
  Proceso                             Hilo
  ----------------------------------- -----------------------------------
  Memoria independiente               Memoria compartida dentro del
                                      proceso

  Entidad pesada                      Entidad ligera

  Comunicación mediante mecanismos    Puede comunicarse mediante
  IPC                                 variables compartidas

  Más costoso de crear                Más ligero

  Independiente                       Pertenece a un proceso
  -----------------------------------------------------------------------

-   **Multihilo:** varios hilos dentro de un mismo proceso.
-   **Multiproceso:** varios procesos independientes.
-   Un proceso tiene como mínimo un hilo.

------------------------------------------------------------------------

## 2. Crear hilos en Java

Hay dos formas principales de crear tareas para ejecutar en hilos:

1.  Extender la clase `Thread`.
2.  Implementar la interfaz `Runnable`.

### 2.1. Extender la clase Thread

Se crea una clase que hereda de `Thread` y sobrescribe el método
`run()`.

``` java
// Creamos una clase que hereda de Thread
public class MiHilo extends Thread {

    // El método run contiene el código que ejecutará el hilo
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Hilo ejecutándose: " + i);
        }
    }
}
```

Clase principal:

``` java
public class Principal {

    public static void main(String[] args) {

        // Creamos un objeto de nuestra clase
        MiHilo hilo = new MiHilo();

        // start() inicia un hilo nuevo que ejecutará run()
        hilo.start();

        System.out.println("Hilo principal");
    }
}
```

**Explicación:**

-   `extends Thread`: nuestra clase hereda de `Thread`.
-   `run()`: contiene las instrucciones que ejecutará el hilo.
-   `new MiHilo()`: crea el objeto.
-   `start()`: inicia un hilo nuevo y hace que se ejecute `run()`.

> **IMPORTANTE:** `start()` y `run()` no son lo mismo.
>
> -   `hilo.start()`: inicia un hilo nuevo.
> -   `hilo.run()`: ejecuta el método directamente en el hilo actual; no
>     crea otro hilo.

### 2.2. Implementar Runnable

Es una forma flexible porque separa la tarea del objeto que representa
al hilo.

``` java
// Creamos una clase que implementa Runnable
public class MiTarea implements Runnable {

    // Método obligatorio de la interfaz Runnable
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Ejecutando tarea: " + i);
        }
    }
}
```

Clase principal:

``` java
public class Principal {

    public static void main(String[] args) {

        // Creamos el objeto que representa la tarea
        MiTarea tarea = new MiTarea();

        // Creamos un Thread y le pasamos la tarea
        Thread hilo = new Thread(tarea);

        // Iniciamos el hilo
        hilo.start();
    }
}
```

**Explicación:**

-   `implements Runnable`: la clase implementa la interfaz.
-   `run()`: contiene el código de la tarea.
-   `new Thread(tarea)`: crea un hilo que ejecutará esa tarea.
-   `start()`: inicia la ejecución en un hilo nuevo.

**¿Por qué utilizar Runnable?**

En Java una clase solo puede heredar de una clase. Si usamos
`extends Thread`, ya estamos ocupando esa herencia. Con
`implements Runnable` podemos heredar de otra clase e implementar
Runnable al mismo tiempo.

### 2.3. Diferencias entre Thread y Runnable

  Thread                             Runnable
  ---------------------------------- ----------------------------------
  Se utiliza `extends Thread`        Se utiliza `implements Runnable`
  La tarea y el hilo están unidos    Separa la tarea del hilo
  No permite heredar de otra clase   Permite heredar de otra clase
  Menos flexible                     Más flexible

### 2.4. Crear un hilo con lambda

Si la tarea es pequeña, podemos usar una expresión lambda:

``` java
// La lambda representa el código de la tarea Runnable
Thread hilo = new Thread(() -> {
    System.out.println("Hola desde otro hilo");
});

// Iniciamos el hilo
hilo.start();
```

------------------------------------------------------------------------

## 3. Métodos principales de Thread

  Método              Para qué sirve
  ------------------- -------------------------------------------------
  `start()`           Inicia un hilo nuevo.
  `run()`             Contiene las instrucciones del hilo.
  `join()`            Espera a que termine otro hilo.
  `sleep(ms)`         Pausa el hilo durante un tiempo.
  `yield()`           Sugiere al planificador que ceda la CPU.
  `interrupt()`       Marca el hilo para interrumpirlo.
  `isAlive()`         Comprueba si el hilo sigue activo.
  `setName()`         Asigna un nombre al hilo.
  `getName()`         Obtiene el nombre del hilo.
  `setPriority()`     Cambia la prioridad.
  `getPriority()`     Consulta la prioridad.
  `currentThread()`   Devuelve el hilo que está ejecutando el código.
  `getState()`        Devuelve el estado del hilo.
  `setDaemon()`       Configura un hilo como demonio.
  `isDaemon()`        Comprueba si es un hilo demonio.

### 3.1. Método sleep()

Sirve para detener temporalmente un hilo.

``` java
public class MiHilo extends Thread {

    @Override
    public void run() {

        for (int i = 0; i < 5; i++) {
            System.out.println(i);

            try {
                // El hilo duerme durante 1 segundo
                Thread.sleep(1000);

            } catch (InterruptedException e) {
                // Restauramos la marca de interrupción y terminamos
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
```

-   `1000` milisegundos = 1 segundo.
-   `sleep()` puede lanzar `InterruptedException`.
-   `sleep()` no libera los bloqueos (`lock`) que tenga el hilo.

### 3.2. Método join()

Hace que el hilo que llama a `join()` espere a que termine el hilo
indicado.

``` java
public class Principal {

    public static void main(String[] args) throws InterruptedException {

        Thread hilo1 = new Thread(() -> {
            System.out.println("Hilo 1 ejecutándose");
        });

        Thread hilo2 = new Thread(() -> {
            System.out.println("Hilo 2 ejecutándose");
        });

        // Iniciamos los dos hilos
        hilo1.start();
        hilo2.start();

        // El hilo principal espera a que termine hilo1
        hilo1.join();

        // Después espera a que termine hilo2
        hilo2.join();

        // Se ejecuta cuando ambos han terminado
        System.out.println("Hilo principal terminado");
    }
}
```

**Diferencia:**

-   `sleep()`: espera un tiempo determinado.
-   `join()`: espera a que termine otro hilo.

### 3.3. Identificar y consultar hilos

``` java
// Devuelve el hilo que está ejecutando esta instrucción
Thread hilo = Thread.currentThread();

// Cambiamos su nombre
hilo.setName("MiHilo");

// Mostramos el nombre
System.out.println(hilo.getName());

// Comprobamos si sigue activo
System.out.println(hilo.isAlive());

// Consultamos su estado
System.out.println(hilo.getState());
```

### 3.4. Hilos demonio (Daemon)

Son hilos que realizan tareas de fondo. La JVM puede finalizar cuando ya
no quedan hilos normales, aunque todavía existan hilos demonio.

``` java
Thread hilo = new Thread(() -> {
    while (true) {
        System.out.println("Ejecutando tarea de fondo");
    }
});

// Se configura como demonio ANTES de start()
hilo.setDaemon(true);

// Iniciamos el hilo
hilo.start();
```

Ejemplo habitual: tareas internas de mantenimiento de la JVM, como el
recolector de basura.

### 3.5. Pools de hilos

Un *pool* es un conjunto de hilos que se reutilizan para ejecutar
diferentes tareas. Se puede utilizar `ExecutorService`.

``` java
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Principal {

    public static void main(String[] args) {

        // Creamos un pool con 2 hilos
        ExecutorService pool = Executors.newFixedThreadPool(2);

        // Enviamos tareas al pool
        pool.submit(() -> System.out.println("Tarea 1"));
        pool.submit(() -> System.out.println("Tarea 2"));

        // No acepta tareas nuevas, pero termina las pendientes
        pool.shutdown();
    }
}
```

-   `newFixedThreadPool(2)`: crea un pool con 2 hilos.
-   `submit()`: envía una tarea.
-   `shutdown()`: deja de aceptar tareas nuevas, pero termina las
    pendientes.
-   `shutdownNow()`: intenta interrumpir las tareas en ejecución.
-   `awaitTermination()`: espera a que termine el pool o se agote el
    tiempo indicado.

------------------------------------------------------------------------

## 4. Estados de un hilo

Podemos consultar el estado mediante `hilo.getState()`.

  Estado            Significado
  ----------------- -----------------------------------------
  `NEW`             Hilo creado, todavía no se ha iniciado.
  `RUNNABLE`        Está preparado o ejecutándose.
  `BLOCKED`         Espera a conseguir un bloqueo (`lock`).
  `WAITING`         Espera indefinidamente a otro hilo.
  `TIMED_WAITING`   Espera durante un tiempo determinado.
  `TERMINATED`      Ha terminado su ejecución.

**Truco para memorizar:**

-   NEW = Nuevo.
-   RUNNABLE = Preparado o ejecutándose.
-   BLOCKED = Bloqueado.
-   WAITING = Esperando.
-   TIMED_WAITING = Esperando un tiempo.
-   TERMINATED = Terminado.

### 4.1. ¿Cómo cambia de estado?

1.  Creamos el hilo → `NEW`.
2.  Ejecutamos `start()` → `RUNNABLE`.
3.  El planificador decide cuándo se ejecuta.
4.  Si espera un bloqueo → `BLOCKED`.
5.  Si ejecuta `wait()` o `join()` sin tiempo → `WAITING`.
6.  Si ejecuta `sleep()` → `TIMED_WAITING`.
7.  Cuando termina `run()` → `TERMINATED`.

> En Java, `RUNNABLE` engloba tanto los hilos preparados para ejecutarse
> como los que están ejecutándose. No existe un estado separado
> `RUNNING` en `Thread.State`.

Ejemplo:

``` java
Thread hilo = new Thread(() -> {
    System.out.println("Ejecutando hilo");
});

// Estado NEW
System.out.println(hilo.getState());

// Iniciamos el hilo
hilo.start();

// Consultamos su estado (puede cambiar rápidamente)
System.out.println(hilo.getState());
```

------------------------------------------------------------------------

## 5. Prioridades de los hilos

Las prioridades indican al planificador qué hilos tienen mayor
preferencia. En Java van del 1 al 10.

  Constante                  Valor
  ------------------------ -------
  `Thread.MIN_PRIORITY`          1
  `Thread.NORM_PRIORITY`         5
  `Thread.MAX_PRIORITY`         10

Por defecto, un hilo hereda la prioridad del hilo que lo crea.

``` java
Thread hilo1 = new Thread(() -> {
    System.out.println("Hilo 1");
});

Thread hilo2 = new Thread(() -> {
    System.out.println("Hilo 2");
});

// Asignamos prioridad mínima
hilo1.setPriority(Thread.MIN_PRIORITY);

// Asignamos prioridad máxima
hilo2.setPriority(Thread.MAX_PRIORITY);

// Consultamos prioridades
System.out.println(hilo1.getPriority());
System.out.println(hilo2.getPriority());

// Iniciamos los hilos
hilo1.start();
hilo2.start();
```

> **IMPORTANTE:** Una prioridad mayor NO garantiza que el hilo se
> ejecute primero. El orden depende del planificador y del sistema
> operativo.

------------------------------------------------------------------------

## 6. Problemas de concurrencia

Cuando varios hilos manipulan al mismo tiempo datos compartidos pueden
aparecer resultados erróneos o incluso paralizarse la ejecución. La
solución general es la sincronización.

Problemas principales:

1.  Condición de carrera.
2.  Inconsistencia de memoria.
3.  Inanición (*starvation*).
4.  Interbloqueo (*deadlock*).

### 6.1. Condición de carrera (Race Condition)

Ocurre cuando varios hilos acceden o modifican un mismo recurso
compartido y el resultado depende del orden de ejecución.

Ejemplo:

``` java
contador++;
```

Aunque parece una única operación, realmente implica:

1.  Leer el valor.
2.  Incrementar el valor.
3.  Guardar el resultado.

Si dos hilos leen el mismo valor antes de actualizarlo, podemos perder
un incremento.

**Solución:** proteger el acceso con mecanismos de sincronización.

### 6.2. Sección crítica

Es la parte del código que accede o modifica un recurso compartido. Debe
protegerse para evitar que varios hilos la ejecuten simultáneamente
cuando eso pueda producir errores.

### 6.3. Otros problemas

  -----------------------------------------------------------------------
  Problema                            Explicación
  ----------------------------------- -----------------------------------
  Condición de carrera                El resultado depende del orden de
                                      ejecución.

  Inconsistencia de memoria           Un hilo no observa correctamente
                                      los cambios realizados por otro.

  Inanición (*Starvation*)            Un hilo espera indefinidamente
                                      porque otros consiguen los
                                      recursos.

  Interbloqueo (*Deadlock*)           Dos o más hilos quedan bloqueados
                                      esperando recursos que tienen los
                                      demás.
  -----------------------------------------------------------------------

------------------------------------------------------------------------

## 7. Mecanismos de sincronización

La sincronización controla el acceso de varios hilos a los recursos
compartidos.

Mecanismos principales:

-   Monitores (`synchronized`).
-   Sincronización condicional (`wait()` y `notify()`).
-   Semáforos (`Semaphore`).
-   Clases atómicas (`AtomicInteger`).
-   Bloqueos (`ReentrantLock`).

### 7.1. Exclusión mutua

Significa que solamente un hilo puede acceder a una sección crítica al
mismo tiempo.

Conceptos importantes:

-   **Exclusión mutua:** solo un hilo entra a la vez.
-   **Progreso:** si la sección está libre, se debe permitir que un hilo
    pueda entrar.
-   **Espera limitada:** ningún hilo debe quedarse esperando
    indefinidamente.

------------------------------------------------------------------------

## 8. Monitores y synchronized

Un monitor permite controlar el acceso a un objeto compartido. En Java
utilizamos la palabra reservada `synchronized`.

Cada objeto tiene asociado un bloqueo llamado `lock`.

Cuando un hilo entra en un método sincronizado:

1.  Intenta conseguir el `lock`.
2.  Si está libre, entra.
3.  Si está ocupado, espera.
4.  Cuando termina el método o sale de la sección sincronizada, libera
    el bloqueo.

### 8.1. Método synchronized

``` java
public class Contador {

    private int valor = 0;

    // Solo un hilo puede ejecutar este método a la vez
    // sobre esta misma instancia
    public synchronized void incrementar() {
        valor++;
    }

    // Consultamos el contador
    public synchronized int getValor() {
        return valor;
    }
}
```

-   `synchronized`: protege el método mediante un bloqueo.
-   `valor++`: incrementa el contador.
-   `getValor()`: devuelve el valor actual.
-   Los métodos sincronizados de la misma instancia utilizan el mismo
    `lock`.

### 8.2. Bloques synchronized

También podemos sincronizar solamente una parte del código.

``` java
public class Contador {

    private int valor = 0;

    public void incrementar() {

        // Sincronizamos únicamente esta sección
        synchronized (this) {
            valor++;
        }
    }
}
```

  -----------------------------------------------------------------------
  Método synchronized                 Bloque synchronized
  ----------------------------------- -----------------------------------
  Protege todo el método              Protege una parte del código

  Más sencillo                        Más flexible

  Puede mantener el bloqueo más       Permite reducir el tiempo de
  tiempo                              bloqueo
  -----------------------------------------------------------------------

**Consejo:** sincroniza la sección crítica más pequeña posible.

### 8.3. synchronized static

Cuando un método es `static synchronized`, el bloqueo pertenece a la
clase y no a una instancia concreta.

``` java
public static synchronized void metodo() {
    // Código protegido mediante el lock de la clase
}
```

Este bloqueo de clase es distinto del bloqueo de cada objeto.

------------------------------------------------------------------------

## 9. Sincronización condicional: wait() y notify()

Estos métodos permiten que los hilos se comuniquen y esperen hasta que
se cumpla una condición.

Son métodos de la clase `Object`, NO de `Thread`.

  Método          Función
  --------------- ---------------------------------------------
  `wait()`        El hilo espera y libera el lock del objeto.
  `notify()`      Despierta a uno de los hilos que esperan.
  `notifyAll()`   Despierta a todos los hilos que esperan.

> **IMPORTANTE:** deben utilizarse dentro de un bloque o método
> `synchronized` que proteja el mismo objeto.

### 9.1. Ejemplo de wait() y notifyAll()

``` java
public class Recurso {

    // Indica si el recurso está preparado
    private boolean preparado = false;

    // Método que espera a que el recurso esté preparado
    public synchronized void esperar() throws InterruptedException {

        // Mientras no esté preparado, esperamos
        while (!preparado) {
            wait(); // Libera el lock y espera una notificación
        }

        System.out.println("Recurso disponible");
    }

    // Método que prepara el recurso
    public synchronized void preparar() {

        preparado = true;

        // Despierta a todos los hilos que esperan
        notifyAll();
    }
}
```

**Explicación paso a paso:**

1.  Un hilo entra en `esperar()`.
2.  Comprueba si `preparado` es falso.
3.  Ejecuta `wait()` y libera el bloqueo.
4.  Otro hilo entra en `preparar()`.
5.  Cambia `preparado` a `true`.
6.  Ejecuta `notifyAll()`.
7.  El primer hilo vuelve a competir por el bloqueo.
8.  Comprueba la condición y continúa.

**¿Por qué utilizamos while y no if?**

Porque un hilo puede despertarse sin que la condición siga siendo
verdadera. Por eso debemos comprobarla de nuevo.

### 9.2. Diferencia entre notify() y notifyAll()

-   `notify()`: despierta a un único hilo en espera.
-   `notifyAll()`: despierta a todos los hilos en espera.
-   Ninguno entrega inmediatamente el bloqueo: los hilos deben volver a
    competir por él.

------------------------------------------------------------------------

## 10. Semáforos (Semaphore)

Un semáforo controla cuántos hilos pueden acceder simultáneamente a un
recurso.

A diferencia de `synchronized`, permite que varios hilos accedan al
recurso al mismo tiempo, siempre que haya permisos disponibles.

Se utiliza la clase:

``` java
import java.util.concurrent.Semaphore;
```

### 10.1. Tipos de semáforos

**Semáforo binario:**

-   Tiene un permiso.
-   Solo permite acceder a un hilo a la vez.
-   Se crea con `new Semaphore(1)`.

**Semáforo contador:**

-   Tiene varios permisos.
-   Permite hasta N accesos simultáneos.
-   `new Semaphore(3)` permite hasta 3 permisos disponibles.

### 10.2. Métodos principales

  Método                 Función
  ---------------------- ------------------------------------
  `acquire()`            Solicita un permiso.
  `release()`            Libera un permiso.
  `availablePermits()`   Consulta los permisos disponibles.

### 10.3. Ejemplo de semáforo

Imaginemos un aparcamiento con capacidad para 3 coches.

``` java
import java.util.concurrent.Semaphore;

public class Aparcamiento {

    // Permitimos que haya 3 coches con permiso simultáneamente
    private static Semaphore semaforo = new Semaphore(3);

    public static void main(String[] args) {

        // Creamos 5 hilos (coches)
        for (int i = 1; i <= 5; i++) {

            final int coche = i;

            new Thread(() -> {

                boolean permisoObtenido = false;

                try {
                    // El coche solicita un permiso
                    semaforo.acquire();
                    permisoObtenido = true;

                    System.out.println("Coche " + coche + " aparcado");

                    // Simulamos que permanece aparcado
                    Thread.sleep(2000);

                    System.out.println("Coche " + coche + " sale");

                } catch (InterruptedException e) {

                    // Restauramos la marca de interrupción
                    Thread.currentThread().interrupt();

                } finally {

                    // Solo liberamos si realmente obtuvimos el permiso
                    if (permisoObtenido) {
                        semaforo.release();
                    }
                }

            }).start();
        }
    }
}
```

**Explicación:**

-   `new Semaphore(3)`: crea 3 permisos.
-   `acquire()`: solicita un permiso.
-   Si no quedan permisos, el hilo espera.
-   `sleep(2000)`: simula el tiempo de aparcamiento.
-   `release()`: devuelve el permiso para que otro hilo pueda entrar.
-   `finally`: permite liberar el permiso aunque se produzca una
    interrupción después de adquirirlo.

### 10.4. Semáforo justo (fair)

Podemos crear un semáforo que conceda permisos siguiendo el orden de
llegada de los hilos que esperan.

``` java
// Semáforo de 3 permisos y acceso justo
Semaphore semaforo = new Semaphore(3, true);
```

-   `true`: intenta respetar el orden de llegada.
-   `false`: no garantiza ese orden (valor predeterminado).

**OJO:** la prioridad de un hilo y la justicia del semáforo son cosas
diferentes.

------------------------------------------------------------------------

## 11. Variables volatile y clases atómicas

Java proporciona otros mecanismos para trabajar con variables
compartidas.

### 11.1. volatile

La palabra `volatile` garantiza que los cambios realizados sobre una
variable sean visibles para los demás hilos.

``` java
public class Ejemplo {

    // Variable compartida entre hilos
    private volatile boolean activo = true;

    public void detener() {
        // Los demás hilos podrán observar el cambio
        activo = false;
    }
}
```

**IMPORTANTE:**

`volatile` NO garantiza que las operaciones compuestas sean atómicas.

Por ejemplo:

``` java
contador++;
```

No es una operación atómica, porque implica leer, incrementar y
escribir.

Se utiliza cuando necesitamos que los hilos observen los cambios de una
variable compartida, pero no necesitamos proteger una operación
compuesta.

### 11.2. AtomicInteger

`AtomicInteger` permite realizar operaciones atómicas sobre un número
entero.

Una operación atómica se realiza como una única operación indivisible.

``` java
import java.util.concurrent.atomic.AtomicInteger;

public class Contador {

    // Creamos un contador atómico inicializado a 0
    private final AtomicInteger valor = new AtomicInteger(0);

    public void incrementar() {
        // Incrementa de forma atómica
        valor.incrementAndGet();
    }

    public int getValor() {
        // Devuelve el valor actual
        return valor.get();
    }
}
```

**Métodos importantes:**

  -----------------------------------------------------------------------
  Método                              Función
  ----------------------------------- -----------------------------------
  `incrementAndGet()`                 Incrementa y devuelve el nuevo
                                      valor.

  `getAndIncrement()`                 Devuelve el valor anterior y
                                      después incrementa.

  `get()`                             Obtiene el valor actual.

  `set(valor)`                        Establece un nuevo valor.
  -----------------------------------------------------------------------

**¿Cuándo utilizarlo?**

Cuando necesitamos sincronizar una única variable, como un contador.

No es suficiente cuando necesitamos mantener varias variables
relacionadas coherentes al mismo tiempo. Por ejemplo, una transferencia
bancaria que resta de una cuenta y suma a otra.

------------------------------------------------------------------------

## 12. Diferencias entre los mecanismos de sincronización

  -----------------------------------------------------------------------
  Mecanismo                           Para qué sirve
  ----------------------------------- -----------------------------------
  `synchronized`                      Permite que solo un hilo entre en
                                      una sección crítica protegida por
                                      el mismo lock.

  `wait()`                            Hace esperar a un hilo y libera el
                                      lock del objeto.

  `notify()`                          Despierta a un hilo en espera.

  `notifyAll()`                       Despierta a todos los hilos en
                                      espera.

  `Semaphore`                         Controla el número de accesos
                                      simultáneos.

  `volatile`                          Garantiza visibilidad de los
                                      cambios.

  `AtomicInteger`                     Permite operaciones atómicas sobre
                                      enteros.

  `ReentrantLock`                     Proporciona un bloqueo explícito y
                                      configurable.
  -----------------------------------------------------------------------

------------------------------------------------------------------------

## 13. Chuleta rápida para el examen

### Crear un hilo

``` java
// Heredando de Thread
class Hilo extends Thread {
    public void run() {
        System.out.println("Hola");
    }
}

// Implementando Runnable
class Tarea implements Runnable {
    public void run() {
        System.out.println("Hola");
    }
}

// Crear e iniciar un hilo con Runnable
Thread hilo = new Thread(new Tarea());
hilo.start();
```

### Métodos que debes conocer

``` java
hilo.start();              // Inicia el hilo
hilo.run();                // Ejecuta el método directamente
hilo.join();               // Espera a que termine otro hilo
Thread.sleep(1000);        // Duerme 1 segundo
hilo.interrupt();          // Marca el hilo para interrumpirlo
hilo.isAlive();            // Comprueba si sigue activo
hilo.getName();            // Obtiene el nombre
hilo.setName("A");         // Cambia el nombre
hilo.getState();           // Consulta el estado
Thread.currentThread();    // Obtiene el hilo actual
```

### Estados

``` java
NEW             // Creado
RUNNABLE        // Preparado o ejecutándose
BLOCKED         // Esperando un lock
WAITING         // Esperando indefinidamente
TIMED_WAITING   // Esperando un tiempo
TERMINATED      // Finalizado
```

### Prioridades

``` java
Thread.MIN_PRIORITY;  // 1
Thread.NORM_PRIORITY; // 5
Thread.MAX_PRIORITY;  // 10

hilo.setPriority(10);
```

Recuerda: la prioridad no garantiza el orden de ejecución.

### Sincronización

``` java
// Método sincronizado
public synchronized void metodo() {
    // Código protegido
}

// Bloque sincronizado
synchronized (this) {
    // Código protegido
}

// Esperar
wait();

// Despertar uno
notify();

// Despertar todos
notifyAll();
```

### Semáforos

``` java
Semaphore semaforo = new Semaphore(3);

semaforo.acquire(); // Solicitar permiso
semaforo.release(); // Liberar permiso
```

### Variables atómicas

``` java
AtomicInteger contador = new AtomicInteger(0);

contador.incrementAndGet(); // Incrementar
contador.get();             // Obtener valor
contador.set(10);            // Establecer valor
```

------------------------------------------------------------------------

## 14. Preguntas típicas de examen

**1. ¿Qué diferencia hay entre `start()` y `run()`?**

-   `start()` inicia un hilo nuevo y hace que se ejecute `run()`.
-   `run()` ejecuta el código directamente, sin crear otro hilo.

**2. ¿Para qué sirve `join()`?**

Para que un hilo espere a que otro termine.

**3. ¿Para qué sirve `sleep()`?**

Para detener temporalmente la ejecución de un hilo.

**4. ¿Qué diferencia hay entre Thread y Runnable?**

Thread es una clase que podemos extender. Runnable es una interfaz que
implementamos para definir una tarea.

**5. ¿Qué es una condición de carrera?**

Es un problema que aparece cuando varios hilos acceden o modifican datos
compartidos y el resultado depende del orden de ejecución.

**6. ¿Qué es una sección crítica?**

Es una parte del código que accede a un recurso compartido y necesita
protección.

**7. ¿Para qué sirve synchronized?**

Para garantizar la exclusión mutua sobre el mismo bloqueo.

**8. ¿Qué diferencia hay entre wait() y sleep()?**

-   `wait()` libera el lock del objeto y espera una notificación.
-   `sleep()` pausa el hilo, pero no libera los locks que tenga.

**9. ¿Qué diferencia hay entre notify() y notifyAll()?**

-   `notify()` despierta a uno.
-   `notifyAll()` despierta a todos.

**10. ¿Para qué sirve Semaphore?**

Para controlar cuántos hilos pueden acceder simultáneamente a un
recurso.

**11. ¿Qué es un Deadlock?**

Es un interbloqueo en el que varios hilos esperan recursos que están
bloqueados por los demás.

**12. ¿Qué diferencia hay entre volatile y AtomicInteger?**

-   `volatile` garantiza visibilidad.
-   `AtomicInteger` permite realizar operaciones atómicas sobre enteros.

------------------------------------------------------------------------

## 15. Lo más importante que debes dominar

1.  Crear hilos con `Thread` y `Runnable`.
2.  Diferenciar `start()`, `run()`, `sleep()` y `join()`.
3.  Conocer los estados y prioridades.
4.  Entender las condiciones de carrera.
5.  Proteger recursos compartidos con `synchronized`.
6.  Comprender `wait()`, `notify()` y `notifyAll()`.
7.  Utilizar `Semaphore`, `acquire()` y `release()`.
8.  Diferenciar `volatile` y `AtomicInteger`.

**Consejo para practicar:** realiza ejercicios de contadores
compartidos, varios hilos que ejecutan tareas simultáneamente, cuentas
bancarias con ingresos y retiradas, y recursos compartidos protegidos
mediante `synchronized` o `Semaphore`.

------------------------------------------------------------------------

*Apuntes de UD2 -- Programación Multihilo (Java). Documento de apoyo
para estudiar y consultar ejemplos de código.*
