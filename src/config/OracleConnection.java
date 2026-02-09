// Paquete donde se encuentra esta clase
package config;

//Importaciones necesarias para manejar la conexion JDBC
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase responsable de administrar la conexion con la base de datos
 *
 * Utiliza el patron Singleton para asegurar que solo exista una unica instacia
 * de conexion durante la ejecucion del programa.
 * **/

public class OracleConnection {

    //Instancia unica de la clase (Singleton)
    private static OracleConnection instance;

    //Objeto Connection representa la conexion activa con la base de datos
    private Connection connection;

    //Datos de configuración de la conexión a Oracle
    // 2. DECLARACIÓN DE VARIABLES Solo las declaramos, no les ponemos valor todavía.
    private String url;
    private String user;
    private String password;

    /**
     * Constructor privado
     * Al inicializar, llama automaticamente al metodo connect()
     */
    // El constructor ahora es privado y recibe los datos
    private OracleConnection(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
        connect();
    }

    /**
     * Metodo encargado de establecer la conexion con la base de datos
     */
    public void  connect() {
        try {
            //Carga el controlador JDBC de Oracle
            Class.forName("oracle.jdbc.driver.OracleDriver");

            //Establece la conexion con los datos definidos
            connection = DriverManager.getConnection(url, user, password);

            System.out.println("Conexion a la base de datos establecida correctamente");
        } catch (ClassNotFoundException|SQLException ex) {
            System.out.println("Error al conectar con Oracle: "+ex.getMessage());
        }
    }

    /**
     * Método estático que devuelve la instancia unica de la clase (Singleton)
     * Implementa el patron de "doble verificación" (double-checked locking)
     * para asegurar que la creación sea segura en entornos con multiples hilos
     * */

    // Nuevo getInstance con parámetros
    public static OracleConnection getInstance(String url, String user, String pass) {
        if (instance == null) {
            synchronized (OracleConnection.class) {
                if (instance == null) {
                    instance = new OracleConnection(url, user, pass);
                }
            }
        }
        return instance;
    }
    // Versión 2: La que usará tu Repositorio para "obtener" la conexión ya existente
    public static OracleConnection getInstance() {
        if (instance == null) {
            throw new RuntimeException("¡Error! Debes inicializar la conexión con parámetros antes de usarla.");
        }
        return instance;
    }

    /**
     * Devuelve la conexión activa a la base de datos.
     *
     * Si la conexión fue cerrada o es nula, intenta reconectarse automaticamente.
     * @return Un objeto Connection válido y activo
     * */
    public Connection getConnection() {
        try {
            //Si la conexión está cerrada o nula, vuelve a conectarse
            if (connection == null || connection.isClosed()){
            System.out.println("Reconectando a Oracle...");
            connect();
            }
        } catch (SQLException e){
            System.out.println("Error verificando la conexion: "+e.getMessage());
            connect();
        }
        return connection;
    }
}
