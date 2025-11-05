import java.io.IOException;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        try{
            InetSocketAddress dir =  new InetSocketAddress("localhost", 7080);
            ServerSocket servidor = new ServerSocket();
            servidor.bind(dir);

            System.out.println("Esperando conexiones...");
            Socket socket =  servidor.accept();
            System.out.println("Cliente conectado");

            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);

            out.println("Hola, Cliente conectado");

            socket.close();
            servidor.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
