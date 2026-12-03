package Ejercicio1;

public class Taquilla {
    private int entradasDisponibles;

    public Taquilla(int entradasIniciales) {
        this.entradasDisponibles = entradasIniciales;
    }

    // procesador sinc de compra de entradas de forma segura.
    public synchronized boolean comprar(String cliente, int cantidad) {
        if (entradasDisponibles >= cantidad) {
            entradasDisponibles -= cantidad;
            System.out.println(cliente + " compró " + cantidad + " entradas. Restantes: " + entradasDisponibles);
            return true;
        } else {
            System.out.println("Rechazo para " + cliente + ": pidió " + cantidad + " entradas, pero solo quedan " + entradasDisponibles);
            return false;
        }
    }

    public synchronized int getEntradasDisponibles() {
        return entradasDisponibles;
    }
}