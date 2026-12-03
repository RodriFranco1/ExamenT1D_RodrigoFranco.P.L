package Ejercicio1;
public class Main1 {
    public static void main(String[] args) {
        // Inventario inicial de 20 entradas según el enunciado
        Taquilla taquilla = new Taquilla(20);
        Thread[] hilosCompradores = new Thread[6];

        // Crear y lanzar los seis hilos Comprador
        for (int i = 1; i <= 6; i++) {
            Comprador comprador = new Comprador("Comprador-" + i, taquilla);
            hilosCompradores[i - 1] = new Thread(comprador);
            hilosCompradores[i - 1].start();
        }

        // Esperar a que todos los hilos terminen
        for (Thread hilo : hilosCompradores) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Proceso de venta finalizado.");
    }
}
