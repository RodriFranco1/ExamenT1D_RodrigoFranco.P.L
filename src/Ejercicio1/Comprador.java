package Ejercicio1;

public class Comprador implements Runnable {
    private String nombre;
    private Taquilla taquilla;

    public Comprador(String nombre, Taquilla taquilla) {
        this.nombre = nombre;
        this.taquilla = taquilla;
    }

    @Override
    public void run() {
        // Genera un número aleatorio de entradas entre 2 y 5
        int cantidad = (int) (Math.random() * 4) + 2;
        taquilla.comprar(nombre, cantidad);
    }
}