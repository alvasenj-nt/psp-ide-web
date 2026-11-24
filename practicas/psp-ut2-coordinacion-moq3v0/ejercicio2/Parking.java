package ejercicio2;

import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Ejercicio 2: control de aforo del parking.
 *
 * Un recinto dispone de un parking de 3 plazas al que llegan 8 coches casi a
 * la vez. El acceso debe impedir que haya más de 3 coches dentro al mismo
 * tiempo y dejar pasar al siguiente en cuanto quede una plaza libre.
 *
 * Pasos a realizar:
 * 1. Añade a la clase Parking un atributo para controlar las 3 plazas y un
 *    contador inicializado a 0 que registre cuántos coches hay aparcados en
 *    cada instante.
 * 2. Completa el método aparcar(String coche):
 *    - Solicita una plaza antes de entrar.
 *    - Una vez dentro, incrementa el contador, muestra un mensaje con el
 *      coche que entra, cuántos coches hay dentro y cuántas plazas quedan
 *      libres, y permanece aparcado entre 200 y 400 ms.
 *    - Si en algún momento el número de coches dentro supera 3, muestra un
 *      mensaje de error.
 *    - Al salir, actualiza el contador y garantiza que la plaza se libere
 *      siempre, incluso si se produce una interrupción o excepción durante
 *      la estancia.
 * 3. Completa getPlazasLibres() para que devuelva las plazas libres
 *    disponibles.
 * 4. No cambies el nombre, los parámetros ni el tipo de retorno de los
 *    métodos públicos, ni el código de main().
 */
public class Parking {

    public void aparcar(String coche) throws InterruptedException {
    }

    public int getPlazasLibres() {
        return 0;
    }

    public static void main(String[] args) throws InterruptedException {
        Parking parking = new Parking();
        Thread[] coches = new Thread[8];

        for (int i = 0; i < 8; i++) {
            final String nombre = "Coche-" + (i + 1);
            coches[i] = new Thread(() -> {
                try {
                    parking.aparcar(nombre);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, nombre);
        }

        for (Thread coche : coches) {
            coche.start();
        }
        for (Thread coche : coches) {
            coche.join();
        }

        int libres = parking.getPlazasLibres();
        System.out.println("Parking vacío. Libres: " + libres);
        System.out.println("Resultado coherente: " + (libres == 3 ? "sí" : "NO"));
    }
}
