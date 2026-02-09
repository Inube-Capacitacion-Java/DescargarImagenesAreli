package service;

import model.Imagen;
import repository.ImagenRepository;
import factory.RepositoryFactory;

import java.util.ArrayList;
import java.util.List;

public class ImagenService {

    //Dependencia hacia el repositorio encargado de descargar y guardar imagenes
    private final ImagenRepository repository;

    public ImagenService() {
        //Se obtiene automaticamente la implementacion concreta desde una fábrica
        //Esto permite cambiar la implementcion (Oracle, local, remota, mock, etc.)
        //sin modificar el codigo del servicio.
        this.repository = RepositoryFactory.getImagenRepository("default");
    }

    /**
     * Descargar varias imagenes desde la API y las guarda en una carpeta destino
     *
     * @param apiUrL del endpoint que devuelve una imagen (cada llamada descarga una)
     * @param carpetaDestino Carpeta local donde se guardaran las imagenes
     * @param cantidad Número de imagenes a decargar
     * @return Lista de objetos Imagen con la información de cada archivo guardado
     * */
    public List<Imagen> descargarVarias(String apiUrL, String carpetaDestino, int cantidad) {

        //Lista donde se iran guardando las imagenes exitosamente descargadas
        List<Imagen> imagenes = new ArrayList<>();

        //Bucle que repite la descarga 'cantidad' veces
        for (int i = 0; i <= cantidad; i++) {

            //Mensaje informativo para el usuario
            System.out.println("Descargando imagen " + i + " de " + cantidad + "...");

            //Llamamos al repositorio para descargar y guardar la imagen
            //La logica de conexion HTTP y almacenamiento está separada aquí
            Imagen img = repository.descargarYGuardar(apiUrL, carpetaDestino);

            //Solo anadimos a la lista si se descargó correctamente
            if (img != null)
                imagenes.add(img);
        }
            //Se retorna la lista con todas las imagenes
            return imagenes;
        }
    }
