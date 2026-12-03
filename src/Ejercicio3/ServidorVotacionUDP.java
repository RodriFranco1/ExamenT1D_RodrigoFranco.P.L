package Ejercicio3;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.Map;

public class ServidorVotacionUDP {
    public static void main(String[] args) {
        int puerto = 7300;

        // Mapa para almacenar el recuento de votos
        Map<String, Integer> votos = new HashMap<>();
        votos.put("JAVA", 0);
        votos.put("PYTHON", 0);
        votos.put("C++", 0);

        try (DatagramSocket socket = new DatagramSocket(puerto)) {
            System.out.println("Servidor UDP escuchando en el puerto " + puerto + "...");
            byte[] buffer = new byte[1024];

            while (true) {
                // Recibir datagrama del cliente
                DatagramPacket paqueteEntrada = new DatagramPacket(buffer, buffer.length);
                socket.receive(paqueteEntrada);

                // Procesar el mensaje recibido
                String votoCliente = new String(paqueteEntrada.getData(), 0, paqueteEntrada.getLength()).trim().toUpperCase();
                InetAddress direccionCliente = paqueteEntrada.getAddress();
                int puertoCliente = paqueteEntrada.getPort();

                String respuesta;

                // Validar voto y actualizar recuento
                if (votos.containsKey(votoCliente)) {
                    votos.put(votoCliente, votos.get(votoCliente) + 1);
                    respuesta = "Servidor -> Voto registrado. Totales -> JAVA: " + votos.get("JAVA") +
                            ", PYTHON: " + votos.get("PYTHON") + ", C++: " + votos.get("C++");
                } else {
                    respuesta = "Servidor -> VOTO NULO";
                }

                // Enviar respuesta de vuelta al cliente
                byte[] bufferRespuesta = respuesta.getBytes();
                DatagramPacket paqueteSalida = new DatagramPacket(
                        bufferRespuesta, bufferRespuesta.length, direccionCliente, puertoCliente
                );
                socket.send(paqueteSalida);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
