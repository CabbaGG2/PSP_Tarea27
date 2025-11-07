import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        InetSocketAddress dir =  new InetSocketAddress("localhost", 7080);

        try(ServerSocket servidor = new ServerSocket()) {

            servidor.bind(dir);

            System.out.println("Esperando conexiones...");
            Socket socket =  servidor.accept();
            System.out.println("Cliente conectado");

            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String mensaje;

            while ((mensaje = in.readLine()) != null) {
                System.out.println("Cliente escribe: " + mensaje);

                if (mensaje.equals("adios")) {
                    System.out.println("cliente ha cerrado la conexión");
                    break;
                }

                out.println("ECO: " + mensaje);
            }

            socket.close();
            System.out.println("Servidor cerrado");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
