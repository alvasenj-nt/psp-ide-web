package ejercicio3;

import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Ejercicio 3: estación de lavado de vehículos.
 *
 * Una nave logística dispone de una estación de lavado con 3 cabinas a la que
 * llegan 8 furgonetas casi a la vez. El control de acceso debe impedir que
 * haya más de 3 furgonetas dentro al mismo tiempo y dejar pasar a la siguiente
 * en cuanto quede una cabina libre.
 *
 * Pasos a realizar:
 * 1. Añade a la clase TunelLavado un atributo para controlar las 3 cabinas y
 *    un contador inicializado a 0 que registre cuántas furgonetas se están
 *    lavando en cada instante.
 * 2. Completa el método lavar(String vehiculo):
 *    - Solicita una cabina antes de entrar.
 *    - Una vez dentro, incrementa el contador, muestra un mensaje con el
 *      vehículo que entra, cuántos hay dentro y cuántas cabinas quedan libres,
 *      y simula el lavado durante un tiempo de entre 200 y 400 ms.
 *    - Si en algún momento el número de vehículos dentro supera 3, muestra un
 *      mensaje de error.
 *    - Al terminar, actualiza el contador y garantiza que la cabina se libere
 *      siempre, incluso si se produce una interrupción o excepción durante el
 *      lavado.
 * 3. Completa getCabinasLibres() para que devuelva las cabinas libres
 *    disponibles.
 * 4. No cambies el nombre, los parámetros ni el tipo de retorno de los
 *    métodos públicos, ni el código de main().
 */
public class TunelLavado {

    public void lavar(String vehiculo) throws InterruptedException {
    }

    public int getCabinasLibres() {
        return 0;
    }

    public static void main(String[] args) throws InterruptedException {
        TunelLavado tunel = new TunelLavado();
        Thread[] furgonetas = new Thread[8];

        for (int i = 0; i < 8; i++) {
            final String nombre = "Furgoneta-" + (i + 1);
            furgonetas[i] = new Thread(() -> {
                try {
                    tunel.lavar(nombre);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, nombre);
        }

        for (Thread f : furgonetas) {
            f.start();
        }
        for (Thread f : furgonetas) {
            f.join();
        }

        int libres = tunel.getCabinasLibres();
        System.out.println("Estación vacía. Libres: " + libres);
        System.out.println("Resultado coherente: " + (libres == 3 ? "sí" : "NO"));
    }
}
