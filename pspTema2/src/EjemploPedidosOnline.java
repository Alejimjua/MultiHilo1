import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;  
import java.util.concurrent.TimeUnit;

public class EjemploPedidosOnline {
    public static void main(String[] args) {
 
        // 1. Creación del pool de hilos
        ExecutorService servicio = Executors.newFixedThreadPool(5);

        // 2. Envío de 20 tareas (pedidos) al pool
        for (int i= 1; i<= 20; i++){
            int idPedido = i;
            servicio.execute(new Runnable(){
                @Override
                public void run() {
                    String hilo = Thread.currentThread().getName();
                    System.out.println("Iniciando pedido " + idPedido + " en " + hilo);
                    try {
                        TimeUnit.MILLISECONDS.sleep((long) (500 + Math.random() * 1500));
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    System.out.println("Terminando " + idPedido + " procesado en " + hilo);
                }
            });
        }

        // 3. Cierre del ExecutorService
        servicio.shutdown();
        System.out.println("Todos los pedidos han sido ENVIADOS para su procesamiento. Esperando finalización...");

        // 4. Bloqueo hasta que todas las tareas terminen
        try {
            // Espera hasta 3 segundos para que todas las tareas se completen.
            if (!servicio.awaitTermination(3, TimeUnit.SECONDS)) {
                System.err.println("¡Alerta! El tiempo de espera ha expirado. Forzando el cierre del servicio.");
                servicio.shutdownNow(); // Intenta detener inmediatamente las tareas en ejecución
            }
        } catch (InterruptedException e) {
            // El hilo principal fue interrumpido mientras esperaba
            servicio.shutdownNow(); // Detiene el pool de hilos de inmediato
            Thread.currentThread().interrupt();
        }

        // Este mensaje ahora solo se imprimirá cuando TODAS las tareas hayan finalizado.
        System.out.println("Todos los pedidos han sido PROCESADOS completamente.");
    }
}