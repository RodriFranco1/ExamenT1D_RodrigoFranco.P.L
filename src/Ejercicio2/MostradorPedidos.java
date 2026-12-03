package Ejercicio2;

import java.util.LinkedList;
import java.util.Queue;

public class MostradorPedidos {
    private final int capacidadMaxima = 3;
    private final Queue<String> cola = new LinkedList<>();
    private int totalRecibidos = 0;
    private int totalPreparados = 0;

    // El mostrador está lleno: el recepcionista espera
    public synchronized void recibirPedido(String pedido) {
        while (cola.size() >= capacidadMaxima) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        cola.add(pedido);
        totalRecibidos++;
        System.out.printf("[RECEPCION] Entra pedido: %s | Cola: %d/%d | Recibidos: %d/12%n",
                pedido, cola.size(), capacidadMaxima, totalRecibidos);
        notifyAll(); // despierta operarios que estén esperando
    }

    // Retira un pedido del mostrador
    public synchronized String prepararPedido(String operario) {
        while (cola.isEmpty() && totalPreparados < 12) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        if (cola.isEmpty() && totalPreparados >= 12) {
            return null; // el operario finaliza
        }

        String pedido = cola.poll();
        notifyAll(); // hay hueco en el mostrador
        return pedido;
    }

    // Registra que un pedido ha sido preparado correctamente
    public synchronized void registrarPreparacion(String operario, String pedido) {
        totalPreparados++;
        System.out.printf("[%s] Preparando pedido: %s | Total preparados: %d/12%n",
                operario, pedido, totalPreparados);
        if (totalPreparados == 12) {
            System.out.println("Todos los pedidos online han sido preparados");
            notifyAll(); // despierta operarios bloqueados
        }
    }

    public synchronized int getTotalRecibidos() {
        return totalRecibidos;
    }
}
