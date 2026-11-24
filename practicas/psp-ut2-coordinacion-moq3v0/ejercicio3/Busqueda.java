package ejercicio3;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * Ejercicio 3: búsqueda en base de datos con tiempo límite.
 *
 * Una aplicación lanza en segundo plano una consulta lenta a la base de datos
 * de empleados mediante la tarea BusquedaEmpleado para no bloquear la carga de
 * la interfaz, esperando como máximo 3 segundos a que lleguen los datos.
 *
 * Pasos a realizar:
 * 1. En el método consultar(Callable<String> tarea), envía la tarea al
 * ejecutor pool y guarda su referencia en una variable llamada resultado.
 * 2. Dentro del bloque try, recupera el valor devuelto por resultado esperando
 * un tiempo máximo de 3 segundos, guárdalo en la variable datos, muéstralo
 * por consola y devuélvelo.
 * 3. No cambies la clase BusquedaEmpleado, los bloques catch y finally ni el
 * método main().
 */
class BusquedaEmpleado implements Callable<String> {

    @Override
    public String call() throws InterruptedException {
        Thread.sleep(1000);
        return "Juan Pérez - Departamento de Ventas";
    }
}

public class Busqueda {

    public static String consultar(Callable<String> tarea) {
        ExecutorService pool = Executors.newSingleThreadExecutor();

        System.out.println("Cargando interfaz...");

        try {
            String datos = null;
            System.out.println("Datos recibidos: " + datos);
            return datos;
        } catch (Exception e) {
            if (e instanceof TimeoutException) {
                System.out.println("Búsqueda cancelada: ha tardado demasiado");
                return "TIMEOUT";
            }
            if (e instanceof ExecutionException) {
                System.out.println("La búsqueda ha fallado: " + e.getCause());
                return "ERROR";
            }
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
                return "INTERRUMPIDA";
            }
            return "ERROR";
        } finally {
            pool.shutdownNow();
        }
    }

    public static void main(String[] args) {
        String datos = consultar(new BusquedaEmpleado());
        boolean ok = "Juan Pérez - Departamento de Ventas".equals(datos);
        System.out.println("Resultado coherente: " + (ok ? "sí" : "NO"));
    }
}
