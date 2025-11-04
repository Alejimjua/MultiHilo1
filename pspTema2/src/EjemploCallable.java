import java.util.concurrent.*;
public class EjemploCallable {

public static void main(String[] args )throws InterruptedException,ExecutionException{
    //Callable es una interfaz funcional que permite que una tarea devuelva un valor y lance excepciones comprobadas.
    Callable<Integer> tarea = ()->{ //función lambda que implementa Callable 
        Thread.sleep(1000);
        return 42;

    };
    // Creamos un pool de hilos con un solo hilo
    ExecutorService pool = Executors.newSingleThreadExecutor();
    // Enviamos la tarea al pool y obtenemos un Future que representa el resultado pendiente
    Future<Integer> resultado = pool.submit(tarea);
    System.out.println("Esperando el resultado...");
    System.out.println("El resultado es: " + resultado.get());
    pool.shutdown();
}


}
