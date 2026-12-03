package Ejercicio2;

public class RecepcionPedidos implements Runnable {
    private MostradorPedidos mostrador;
    private int idReceptor;

    public RecepcionPedidos(MostradorPedidos mostrador, int idReceptor) {
        this.mostrador = mostrador;
        this.idReceptor = idReceptor;
    }
    @Override
    public void run() {
        for (int i = 1; i <=6; i++) {
            String idPedido = "R" + idReceptor + "-" + i;
            mostrador.recibirPedido(idPedido);
            try {
                Thread.sleep(100); // Pausa
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }



}
