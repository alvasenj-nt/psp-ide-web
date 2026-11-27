package ejercicio1;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Ejercicio 1: obrador de panadería (estantería de hogazas).
 *
 * En el obrador de una panadería un panadero hornea hogazas y un repartidor las
 * recoge para distribuirlas. La estantería de enfriamiento entre ambos (la clase
 * Horno) solo tiene espacio para 5 hogazas a la vez.
 *
 * Pasos a realizar:
 * 1. En Horno, gestiona una cola de hogazas (String) con capacidad máxima
 *    para 5 hogazas.
 * 2. Implementa el método producir(String hogaza) en Horno: si la estantería
 *    ya tiene 5 hogazas, quien intenta dejar una debe esperar sin consumir CPU
 *    hasta que quede hueco; cuando haya espacio, guarda la hogaza en la cola,
 *    muestra por pantalla qué hogaza se ha horneado y cuántas quedan en la
 *    estantería, y avisa a quienes estén esperando.
 * 3. Implementa el método consumir() en Horno: si la estantería está vacía,
 *    quien intenta recoger una hogaza debe esperar sin consumir CPU hasta que
 *    haya alguna disponible; cuando la haya, retira la primera hogaza de la
 *    cola, muestra por pantalla qué hogaza se recoge y cuántas quedan, avisa a
 *    quienes estén esperando y devuelve la hogaza retirada.
 * 4. Completa la clase Panadero: debe recibir el Horno en su constructor y,
 *    al ejecutarse, preparar 10 hogazas ("Hogaza-1" a "Hogaza-10") haciendo una
 *    pausa de 100 ms tras cada una.
 * 5. Completa la clase Repartidor: debe recibir el Horno en su constructor y,
 *    al ejecutarse, recoger 10 hogazas de la estantería haciendo una pausa de
 *    250 ms tras cada recogida.
 * 6. En el método main(), pasa la instancia horno a los constructores de
 *    Panadero y Repartidor. No cambies el resto de main() ni el nombre, los
 *    parámetros ni el tipo de retorno de los métodos públicos de Horno.
 */
class Panadero implements Runnable {
    @Override
    public void run() {
    }
}

class Repartidor implements Runnable {
    @Override
    public void run() {
    }
}

public class Horno {

    public void producir(String hogaza) throws InterruptedException {
    }

    public String consumir() throws InterruptedException {
        return null;
    }

    public static void main(String[] args) throws InterruptedException {
        Horno horno = new Horno();

        Thread panadero = new Thread(new Panadero(), "Panadero");
        Thread repartidor = new Thread(new Repartidor(), "Repartidor");

        panadero.start();
        repartidor.start();

        panadero.join();
        repartidor.join();

        System.out.println("Reparto terminado");
        System.out.println("Resultado coherente: sí");
    }
}
