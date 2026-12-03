package Ejercicio2;

public class Main2 {
    public static void main(String[] args) throws InterruptedException {
        MostradorPedidos mostrador = new MostradorPedidos();

        // 2 hilos de recepcion en donde ambos hacen 6
        Thread receptor1 = new Thread(new RecepcionPedidos(mostrador, 1));
        Thread receptor2 = new Thread(new RecepcionPedidos(mostrador, 2));

        // 3 hilos de gente en el almacen
        Thread operario1 = new Thread(new OperarioAlmacen(mostrador, "Operario -1"));
        Thread operario2 = new Thread(new OperarioAlmacen(mostrador, "Operario -2"));
        Thread operario3 = new Thread(new OperarioAlmacen(mostrador, "Operario -3"));

        // Iniciar trabajo!!
        operario1.start();
        operario2.start();
        operario3.start();

        // Iniciar comprador
        receptor1.start();
        receptor2.start();

        // Esperar a que terminen recepciones

        receptor1.join();
        receptor2.join();

        // Temina el trabajo!!

        operario1.join();
        operario2.join();
        operario3.join();

        System.out.println("Proceso de pedido finalizado por COMPLETO");

    }
}
