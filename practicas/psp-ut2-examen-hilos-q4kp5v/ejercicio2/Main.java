package ejercicio2;

/**
 * Turno de dispensación del ejercicio 2 (solo lectura).
 *
 * Crea una farmacia con 150 cajas de analgésicos y 150 de antibióticos y pone
 * a trabajar a la vez cuatro terminales de planta: dos dispensan analgésicos y
 * dos dispensan antibióticos, hasta 100 intentos cada uno.
 *
 * Al terminar, muestra las cajas dispensadas de cada cámara, comprueba que el
 * inventario cuadra y muestra el tiempo total empleado.
 */
public class Main {

    private static final int DISPENSACIONES_POR_TERMINAL = 100;

    public static void main(String[] args) throws InterruptedException {
        Farmacia farmacia = new Farmacia(150, 150);
        int[] dispensadas = new int[4];

        Thread[] terminales = {
            new Thread(() -> dispensadas[0] = pedirAnalgesicos(farmacia), "Terminal-AN-A"),
            new Thread(() -> dispensadas[1] = pedirAnalgesicos(farmacia), "Terminal-AN-B"),
            new Thread(() -> dispensadas[2] = pedirAntibioticos(farmacia), "Terminal-AT-A"),
            new Thread(() -> dispensadas[3] = pedirAntibioticos(farmacia), "Terminal-AT-B"),
        };

        long inicio = System.currentTimeMillis();
        for (Thread t : terminales) {
            t.start();
        }
        for (Thread t : terminales) {
            t.join();
        }
        long duracion = System.currentTimeMillis() - inicio;

        int totalAN = dispensadas[0] + dispensadas[1];
        int totalAT = dispensadas[2] + dispensadas[3];
        System.out.println("Analgésicos: dispensados " + totalAN + ", disponibles " + farmacia.getStockAnalgesicos());
        System.out.println("Antibióticos: dispensados " + totalAT + ", disponibles " + farmacia.getStockAntibioticos());
        boolean coherente = totalAN + farmacia.getStockAnalgesicos() == 150
                && totalAT + farmacia.getStockAntibioticos() == 150;
        System.out.println("Resultado coherente: " + (coherente ? "sí" : "NO"));
        System.out.println("Tiempo del turno: " + duracion + " ms");
    }

    private static int pedirAnalgesicos(Farmacia farmacia) {
        int total = 0;
        for (int i = 0; i < DISPENSACIONES_POR_TERMINAL; i++) {
            if (farmacia.dispensarAnalgesico()) {
                total++;
            }
        }
        return total;
    }

    private static int pedirAntibioticos(Farmacia farmacia) {
        int total = 0;
        for (int i = 0; i < DISPENSACIONES_POR_TERMINAL; i++) {
            if (farmacia.dispensarAntibiotico()) {
                total++;
            }
        }
        return total;
    }
}
