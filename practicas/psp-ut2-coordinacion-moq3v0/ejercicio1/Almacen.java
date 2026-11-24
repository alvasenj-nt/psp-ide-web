package ejercicio1;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Ejercicio 1: cocina de restaurante (pase de platos).
 *
 * En la cocina de un restaurante un cocinero prepara platos y un camarero los
 * recoge para llevarlos al comedor. El mostrador de pase entre ambos (la clase
 * Almacen) solo tiene espacio para 5 platos a la vez.
 *
 * Pasos a realizar:
 * 1. En Almacen, gestiona una cola de platos (String) con capacidad máxima
 *    para 5 platos.
 * 2. Implementa el método producir(String plato) en Almacen: si el mostrador
 *    ya tiene 5 platos, quien intenta dejar uno debe esperar sin consumir CPU
 *    hasta que quede hueco; cuando haya espacio, guarda el plato en la cola,
 *    muestra por pantalla qué plato se ha preparado y cuántos quedan en el
 *    mostrador, y avisa a quienes estén esperando.
 * 3. Implementa el método consumir() en Almacen: si el mostrador está vacío,
 *    quien intenta recoger un plato debe esperar sin consumir CPU hasta que
 *    haya alguno disponible; cuando lo haya, retira el primer plato de la
 *    cola, muestra por pantalla qué plato se recoge y cuántos quedan, avisa a
 *    quienes estén esperando y devuelve el plato retirado.
 * 4. Completa la clase Cocinero: debe recibir el Almacen en su constructor y,
 *    al ejecutarse, preparar 10 platos ("Plato-1" a "Plato-10") haciendo una
 *    pausa de 100 ms tras cada plato.
 * 5. Completa la clase Camarero: debe recibir el Almacen en su constructor y,
 *    al ejecutarse, recoger 10 platos del mostrador haciendo una pausa de
 *    250 ms tras cada recogida.
 * 6. En el método main(), pasa la instancia almacen a los constructores de
 *    Cocinero y Camarero. No cambies el resto de main() ni la firma de los
 *    métodos de Almacen.
 */
class Cocinero implements Runnable {
    @Override
    public void run() {
    }
}

class Camarero implements Runnable {
    @Override
    public void run() {
    }
}

public class Almacen {

    public void producir(String plato) throws InterruptedException {
    }

    public String consumir() throws InterruptedException {
        return null;
    }

    public static void main(String[] args) throws InterruptedException {
        Almacen almacen = new Almacen();

        Thread cocinero = new Thread(new Cocinero(), "Cocinero");
        Thread camarero = new Thread(new Camarero(), "Camarero");

        cocinero.start();
        camarero.start();

        cocinero.join();
        camarero.join();

        System.out.println("Servicio terminado");
        System.out.println("Resultado coherente: sí");
    }
}
