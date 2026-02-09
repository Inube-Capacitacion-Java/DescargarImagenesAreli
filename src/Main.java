import factory.RepositoryFactory;
import controller.ImagenController;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Primero preguntamos el nombre
        System.out.println("=== BIENVENIDO AL SISTEMA ===");
        String respuesta;
        do {
            System.out.println("Escribe tu nombre de usuario (Areli / Linmax / Rodolfo): ");
            String user = scanner.nextLine();

            // 2. IMPORTANTE: El Factory configura la conexión con los datos de ese usuario
            // Esto reemplaza al antiguo OracleConnection.getInstance()
            RepositoryFactory.getImagenRepository(user);

            // 3. Configuración de descarga
            String apiUrL = "https://picsum.photos/300/200";
            String carpetaDestino = "imagenes-descargadas";

            // 4. Leer cantidad
            System.out.println("Hola " + user + ", ¿Cuántas imágenes quieres descargar?: ");
            int cantidad = scanner.nextInt();

            // 5. El controlador hace su magia
            ImagenController controller = new ImagenController();
            controller.descargarVariasImagenes(apiUrL, carpetaDestino, cantidad);

            System.out.println("Desea hacer otra conexion? (s/n)");
            while (!scanner.hasNext("snSN")) {
                System.out.println("Error: Solo se permite 's' o 'n'.");
                System.out.print("¿Deseas continuar? (s/n): ");
                scanner.next();
            }
            respuesta = scanner.next().toLowerCase();

        } while (!respuesta.equals("n"));
        System.out.println("¡Proceso terminado con éxito!");
    }
}