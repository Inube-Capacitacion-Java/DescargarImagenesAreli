//Paquete donde se encuentra la clase
package repository;
//Importamos el modelo Imagen
import model.Imagen;

/**
 * Interfaz que define el contrato para las operaciones relacionadas con imagenes.
 *
 * En una arquitectura limpia o por capas, el repositorio se encarga de la comunicacion
 * con la fuente de datos (por ejemplo, un servicio externo o una base de datos).
 * */
public interface ImagenRepository {
    /**
     * Metodo abstracto que debe implementarse en una clase concreta
     *
     * Sus funciones descargar una imagen desde una URL de una API y guardarla
     * en una carpeta local del sistema
     * @param apiUrl
     * @param carpetaDestino
     * @return Un objeto de tipo Imagen que contiene los datos de la imagen descargada.
     * **/
    Imagen descargarYGuardar(String apiUrl, String carpetaDestino);

}

