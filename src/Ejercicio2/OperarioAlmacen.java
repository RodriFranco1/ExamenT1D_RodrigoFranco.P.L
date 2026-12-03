package Ejercicio2;

public class OperarioAlmacen implements Runnable {
    private MostradorPedidos mostrador;
    private String nombreOperario;
    private int preparadosPropios = 0;

    public OperarioAlmacen(MostradorPedidos mostrador, String nombreOperario) {
        this.mostrador = mostrador;
        this.nombreOperario = nombreOperario;
    }

    @Override
    public void run() {
        while (true) {
            String pedido = mostrador.prepararPedido(nombreOperario);
            if (pedido == null) {
                break; // Si no hay trabajo, no trabaja
            }
            System.out.println("[" + nombreOperario + "] Recoge Pedido-" + pedido);

            try {
                // Prepara el pedido a la vel pedida 250/450 ms
                int tiempoPreparacion = 250 + (int) (Math.random() * 201);
                Thread.sleep(tiempoPreparacion);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            mostrador.registrarPreparacion(nombreOperario, pedido);
            preparadosPropios++;
        }
        System.out.println("[" + nombreOperario + "] Finaliza. Pedidos propios preparados: " + preparadosPropios);
    }

}
