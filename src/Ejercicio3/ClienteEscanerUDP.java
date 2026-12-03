package Ejercicio3;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class ClienteEscanerUDP {
    public static void main(String[] args) {
        String servidorIp = "localhost";
        int puertoServidor = 7300;

        try (DatagramSocket socket = new DatagramSocket();
             Scanner scanner = new Scanner(System.in)) {

            InetAddress direccionServidor = InetAddress.getByName(servidorIp);
            System.out.println("Cliente de votacion UDP (servidor " + servidorIp + ":" + puertoServidor + ")");
            System.out.println("OPCIONES: Java | Python | C++ (escribe salir para terminar)");

            while (true) {
                System.out.print("Voto: ");
                String voto = scanner.nextLine();
                if (voto.equalsIgnoreCase("SALIR")) {
                    break;
                }

                // Enviar datagrama al servidor
                byte[] bufferEnvio = voto.getBytes();
                DatagramPacket paqueteEnvio = new DatagramPacket(
                        bufferEnvio, bufferEnvio.length, direccionServidor, puertoServidor
                );
                socket.send(paqueteEnvio);

                // Recibir respuesta del servidor
                byte[] bufferRecepcion = new byte[1024];
                DatagramPacket paqueteRecepcion = new DatagramPacket(bufferRecepcion, bufferRecepcion.length);
                socket.receive(paqueteRecepcion);

                String respuesta = new String(paqueteRecepcion.getData(), 0, paqueteRecepcion.getLength());
                System.out.println(respuesta);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}