package ejercicio2;

/**
 * Ejercicio 2: dispensador automático de farmacia hospitalaria.
 *
 * La clase Farmacia gestiona el inventario de dos cámaras independientes
 * (Analgésicos y Antibióticos) mientras varios terminales de planta dispensan
 * cajas e ingresan reposiciones simultáneamente (consulta Main.java).
 *
 * Requisitos:
 * - El recuento de cajas disponibles de cada cámara debe ser siempre exacto y
 *   nunca pueden dispensarse más cajas que las existentes.
 * - Las operaciones sobre cámaras distintas no deben estorbarse entre sí, y
 *   la espera entre terminales debe durar únicamente lo imprescindible para que
 *   el turno de dispensación se complete en el menor tiempo posible.
 * - No cambies el nombre, los parámetros ni el tipo de retorno de los métodos
 *   públicos, ni elimines la llamada a imprimirEtiqueta().
 */
public class Farmacia {

    private int stockAnalgesicos;
    private int stockAntibioticos;

    public Farmacia(int stockAnalgesicos, int stockAntibioticos) {
        this.stockAnalgesicos = stockAnalgesicos;
        this.stockAntibioticos = stockAntibioticos;
    }

    public void reponerAnalgesicos(int cajas) {
        synchronized (this) {
            stockAnalgesicos += cajas;
        }
    }

    public void reponerAntibioticos(int cajas) {
        synchronized (this) {
            stockAntibioticos += cajas;
        }
    }

    /** Si queda alguna caja de analgésicos, la dispensa, imprime la etiqueta y devuelve true. */
    public boolean dispensarAnalgesico() {
        synchronized (this) {
            if (stockAnalgesicos == 0) {
                return false;
            }
            stockAnalgesicos--;
            imprimirEtiqueta("Analgésico");
            return true;
        }
    }

    /** Si queda alguna caja de antibióticos, la dispensa, imprime la etiqueta y devuelve true. */
    public boolean dispensarAntibiotico() {
        synchronized (this) {
            if (stockAntibioticos == 0) {
                return false;
            }
            stockAntibioticos--;
            imprimirEtiqueta("Antibiótico");
            return true;
        }
    }

    public int getStockAnalgesicos() {
        synchronized (this) {
            return stockAnalgesicos;
        }
    }

    public int getStockAntibioticos() {
        synchronized (this) {
            return stockAntibioticos;
        }
    }

    /** Simula la impresión física de la etiqueta de trazabilidad. */
    private void imprimirEtiqueta(String tipo) {
        try {
            Thread.sleep(2);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
