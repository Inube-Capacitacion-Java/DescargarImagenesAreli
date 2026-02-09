package repository;

//Importamos la clase de conexión a Oracle

import config.OracleConnection;

//Importamos el modelo Imagen
import model.Imagen;

//Importaciones necesarias para manejar archivos, red y base de datos
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


/**
 * Clase que implementa la interfaz ImagenRepository.
 * *
 * Su función es descargar una imagen desde una API externa
 * y guardar su información (metadatos) en una base de datos Oracle
 *
 **/
public class ImagenRepositoryImpl implements ImagenRepository {
    /**
     * Implementación del método descargarYGuardar
     *
     * @param apiUrl         URL desde donde se descarara la imagen
     * @param carpetaDestino Carpeta local donde se almacenara la imagen descargada
     *                       //@param  Un objeto Imagen con la information generada (id, url, nombreArchivo)
     *
     */

    @Override
    public Imagen descargarYGuardar(String apiUrl, String carpetaDestino) {

        try {
            //Descargar imagen desde la API

            //Crea un objeto URL con la direccion proporcionada
            URL url = new URL(apiUrl);
            //Abre la conexion HTTP
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            //Define el metodo HTTP como GET (descarga de datos)
            connection.setRequestMethod("GET");

            //Genera un nombre unico para la imagen usando la hora actual del sistema
            String nombreArchivo = "imagen_" + System.currentTimeMillis() + ".jpg";

            //Crea el archivo de destino donde se guardara la imagen
            File destino = new File(carpetaDestino, nombreArchivo);

            //Si la carpeta destino no existe, se crea automáticamente
            if (!destino.getParentFile().exists()) {
                destino.getParentFile().mkdir();
            }

            //Abre flujos de entrada/salida para copiar los datos de la red al disco
            try (InputStream in = connection.getInputStream();
                 FileOutputStream out = new FileOutputStream(destino)) {
                byte[] buffer = new byte[1024]; //Tamaño de bloque de lectura (1KB)
                int bytesLeidos;

                //Lee los bytes de la conexion y los escribe en el archivo local
                while ((bytesLeidos = in.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesLeidos);
                }
            }
            System.out.println(("Imagen descargada: " + destino.toString()));
            //Crea un objeto Imagen con los datos de la descarga
            Imagen imagen = new Imagen(apiUrl, nombreArchivo);

            // Guardar metadatos en la base de datos Oracle
            guardarEnBase(imagen);

            //Devuelve el objeto Imagen creado
            return imagen;

        } catch (IOException io) {
            System.err.println("Error al descargar imagen: " + io.getMessage());
            return null;
        }
    }


    /**
     * Metodo privado que guarda los metadatos de la imegen en la base de datos de Oracle
     *
     * @param imagen Objeto Imagen con la información a almacenar
     *
     **/
    private void guardarEnBase(Imagen imagen) {
        //Consulta SQL para insertar los datos en la tabla IMAGENES
        String sql = "INSERT INTO IMAGENES (ID, URL, NOMBRE_ARCHIVO) VALUES (?,?,?)";
        //try-with-resources: garantiza que la conexion y el PreparedStatement se cierren automaticamente
        try (Connection conn = OracleConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            //Asignamos los valores de la imagen a los parametros de la consulta
            ps.setString(1, imagen.getId());
            ps.setString(2, imagen.getUrl());
            ps.setString(3, imagen.getNombreArchivo());

            //Ejecuta la inserción en la base de datos
            ps.executeUpdate();

            System.out.println("Imagen guardada en Oracle: " + imagen.getNombreArchivo());
        } catch (SQLException e) {
            System.err.println("Error al guardar en Oracle: " + e.getMessage());
        }
    }
}
